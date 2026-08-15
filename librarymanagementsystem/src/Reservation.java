import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {
    private final UUID reservationId;
    private User user;
    private Book book;
    private int bookReserveCnt;
    private final LocalDateTime reservationDate;
    private LocalDateTime expiryTime;
    private ReservationStatus reservationStatus;

    public Reservation(User user, Book book){
        this.reservationId = UUID.randomUUID();
        this.user = user;
        this.book = book;
        this.reservationDate = LocalDateTime.now();
        this.reservationStatus = ReservationStatus.ACTIVE;
    }

    public void markReady(){
        this.reservationStatus = ReservationStatus.READY;
        this.expiryTime = LocalDateTime.now().plusDays(Config.RESERVE_VALIDATE_DAYS);
    }

    public void markFullFilled(){
        this.reservationStatus=  ReservationStatus.FULFILLED;
    }

    public void markExpired(){
        this.reservationStatus = ReservationStatus.EXPIRED;
    }

    public Book getBook() {
        return book;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public UUID getReservationId() {
        return reservationId;
    }

    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }
}
