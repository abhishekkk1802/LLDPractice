import java.time.LocalDate;
import java.time.LocalTime;

public class ValidityRule implements Rule{

    @Override
    public boolean evaluate(OfferContext context) {
        Offer offer = context.getOffer();
        LocalDate today = LocalDate.now();
        LocalTime currentTime = LocalTime.now();

        boolean validDate = today.isBefore(offer.getEndDate()) && today.isAfter(offer.getStartDate());

        boolean validTime = currentTime.isBefore(offer.getEndTime()) && currentTime.isAfter(offer.getStartTime());

        return validDate && validTime;
    }
}
