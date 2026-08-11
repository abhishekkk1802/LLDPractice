public class CityRule implements Rule{
    @Override
    public boolean evaluate(OfferContext context) {
        Offer offer = context.getOffer();
        User user = context.getUser();

        return  offer.getCity().equalsIgnoreCase(user.getCity());
    }
}
