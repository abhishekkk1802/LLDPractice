import java.time.LocalDateTime;
import java.util.UUID;

public class Borrow {
    private UUID borrowId;
    private User user;
    private BookCopy bookCopy;
    private LocalDateTime borrowedDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;

    public Borrow(){
        this.borrowId = UUID.randomUUID();
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setBookCopy(BookCopy bookCopy) {
        this.bookCopy = bookCopy;
    }

    public void setBorrowedDate(LocalDateTime borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public void setDueDate(LocalDateTime borrowedDate) {
        this.dueDate = borrowedDate.plusDays(Config.BOOK_RETURN_DAYS);
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public LocalDateTime getBorrowedDate() {
        return borrowedDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public User getUser() {
        return user;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public UUID getBorrowId() {
        return borrowId;
    }
}
