import java.time.temporal.ChronoUnit;

public class LateFineStrategy implements FineStrategy{
    @Override
    public double calculateFee(Borrow borrow) {
        if(borrow.getReturnDate()==null)return 0;

        if(!borrow.getReturnDate().isAfter(borrow.getDueDate())){
            return 0;
        }

        int noOfLateDays = Math.toIntExact(ChronoUnit.DAYS.between(borrow.getReturnDate(), borrow.getDueDate()));

        return borrow.getUser().getUserType().getFinePerDay()*noOfLateDays;
    }
}
