import java.util.UUID;

public class BookCopy {
    private final UUID copyId;
    private BookStatus bookStatus;

    public BookCopy(){
        this.copyId = UUID.randomUUID();
    }

    public BookStatus getBookStatus() {
        return bookStatus;
    }

    public UUID getCopyId() {
        return copyId;
    }

    public void changeBorrowedBookStatus(){
        bookStatus = BookStatus.AVAILABLE;
    }

    public void borrow() {
        if (bookStatus != BookStatus.AVAILABLE) {
            throw new IllegalStateException("Copy is not available");
        }

        bookStatus = BookStatus.BORROWED;
    }

    public void reserve() {
        if (bookStatus != BookStatus.AVAILABLE) {
            throw new IllegalStateException("Copy is not available");
        }

        bookStatus = BookStatus.RESERVED;
    }

    public void release() {
        bookStatus = BookStatus.AVAILABLE;
    }

}
