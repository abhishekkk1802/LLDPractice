import java.time.LocalDateTime;
import java.util.*;

public class Library {
    private UUID libraryId;
    private final Map<UUID,Borrow> activeBorrows;
    private final Map<User, List<Borrow>> borrowerHistory; // each book is borrowed multiple times
    private final Map<User, List<Reservation>> reservationHistory;  // each user reserved how may books
    private final Map<String ,Queue<Reservation>> reservationQueue;

    private final FineStrategy fineStrategy;// same book is reserved by how many users

    public Library() {
        this.fineStrategy=new LateFineStrategy();
        this.activeBorrows = new HashMap<>();
        this.reservationQueue = new HashMap<>();
        this.libraryId = UUID.randomUUID();
        this.borrowerHistory = new HashMap<>();
        this.reservationHistory = new HashMap<>();
    }

    public BookCopy borrow(User user,Book book){
        Borrow borrow = new Borrow();
        BookCopy copy = book.findAvailableBook();

        if(copy==null) {
            throw new RuntimeException("Book is Not available you can reserve it.");
        }

        int borrowedCount = 0;

        for (Borrow bor : activeBorrows.values()) {
            if (bor.getUser().equals(user)) {
                borrowedCount++;
            }
        }

        // check whether the staff user or a normal user
        if(borrowedCount>=user.getUserType().getMaxBorrowedLimit())throw new RuntimeException("you have already reached the maximum borrow limit");

        copy.borrow();

        borrow.setBookCopy(copy);
        borrow.setUser(user);

        LocalDateTime now = LocalDateTime.now();
        borrow.setBorrowedDate(now);
        borrow.setDueDate(now);
        activeBorrows.put(borrow.getBorrowId(),borrow);

        borrowerHistory.computeIfAbsent(user,u->new ArrayList<>()).add(borrow);
        return copy;
    }

    public Reservation reserveBook(User user, Book book) {

        if (book.findAvailableBook() != null) {
            throw new RuntimeException(
                    "Book is available. Please borrow it."
            );
        }

        // check book is already reserved by the user or not
        List<Reservation> userRes = reservationHistory.getOrDefault(user,new ArrayList<>());

        for(Reservation r:userRes){
            if(Objects.equals(r.getBook().getISBN(), book.getISBN()))throw new RuntimeException("book is already reserved by you");
        }

        //check if user is not reached the maximum reservation.
        if(userRes.size()>=Config.MAX_RESERVATION_PER_USER)throw new RuntimeException("you have already reached the maximum reservation limit");

        // reserved the book for the user
        Reservation reservation1 = new Reservation(user,book);

        reservationHistory.computeIfAbsent(user,k->new ArrayList<>()).add(reservation1);
        reservationQueue.computeIfAbsent(book.getISBN(), k->new LinkedList<>()).add(reservation1);

        return reservation1;
    }

    public double returnBook(User user,Book book, UUID borrowId){

        Borrow b = activeBorrows.get(borrowId);
        if(b==null){
            throw new RuntimeException("invalid or already returned book");
        }

        if(!b.getUser().equals(user)){
            throw new RuntimeException("this borrow doesn't belong to the user");
        }

        b.setReturnDate(LocalDateTime.now());

        // changed book status to available;
        BookCopy bookCopy = b.getBookCopy();
        bookCopy.changeBorrowedBookStatus();

        // remove the borrow from the user
        activeBorrows.remove(borrowId);

        // Handle returned copy
        BookCopy bookCopy1 = b.getBookCopy();

        handleReturnedCopy(book, bookCopy);

        return fineStrategy.calculateFee(b);
    }

    private void handleReturnedCopy(Book book, BookCopy bookCopy) {

        Queue<Reservation> queue =
                reservationQueue.get(book.getISBN());

        if (queue == null || queue.isEmpty()) {
            bookCopy.release();
            return;
        }

        // Find first valid reservation
        while (!queue.isEmpty()) {

            Reservation reservation = queue.peek();

            if (reservation.getReservationStatus() == ReservationStatus.EXPIRED) {
                queue.poll();
                continue;
            }

            // First valid reservation gets the copy
            reservation.markReady();

            bookCopy.reserve();

            return;
        }

        // All reservations were expired
        bookCopy.release();
    }

    private boolean alreadyBorrowed(User user, Book book) {

        for (Borrow borrow : activeBorrows.values()) {

            if (!borrow.getUser().equals(user)) {
                continue;
            }

            for (BookCopy copy : book.getBookCopies()) {

                if (copy.equals(borrow.getBookCopy())) {
                    return true;
                }
            }
        }

        return false;
    }

}
