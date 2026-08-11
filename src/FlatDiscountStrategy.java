public class FlatDiscountStrategy implements DiscountStrategy{
    @Override
    public double calculate(Cart cart, Offer offer) {
        double discount = offer.getDiscountValue();

        return Math.min(discount, cart.getTotalAmount());
    }
}
