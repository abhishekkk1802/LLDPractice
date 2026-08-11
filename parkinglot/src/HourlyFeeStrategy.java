import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeStrategy implements ParkingFeeStrategy{

    @Override
    public double calculateFee(ParkingTicket ticket) {
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = ticket.getExitTime();

        long min = Duration.between(entryTime,exitTime)
                .toMinutes();

        long hours = (long) Math.ceil(min/60.0);

        double fee = 0;

        if(hours>=0)fee+=4;

        if(hours>=1)fee+=3.5;

        if(hours>=2)fee+=3.0;

        if(hours>=3)fee+=(hours-3)*2.5;

        return  fee;
    }
}
