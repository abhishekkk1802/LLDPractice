public class SuperMarketRule implements Rule{
    @Override
    public boolean evaluate(OfferContext context) {

        Offer offer = context.getOffer();
        Cart cart = context.getCart();

        return offer.getSuperMktId().equals(cart.getSuperMarketId());
    }
}
