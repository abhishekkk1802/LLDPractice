import java.util.List;

public class Book {
    private String title;
    private String ISBN;
    private List<Authors> authors;
    private List<BookCopy> bookCopies;

    public BookCopy findAvailableBook(){
        for(BookCopy copy: bookCopies){
            if(copy.getBookStatus()==BookStatus.AVAILABLE)return copy;
        }
        return null;
    }

    public BookCopy getBorrowedBook(){
        for(BookCopy copy: bookCopies){
            if(copy.getBookStatus()==BookStatus.BORROWED)return copy;
        }
        return null;
    }

    public String getISBN() {
        return ISBN;
    }

    public List<BookCopy> getBookCopies() {
        return bookCopies;
    }
}
