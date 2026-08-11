public class PercentageDiscountStrategy implements DiscountStrategy{
    @Override
    public double calculate(Cart cart, Offer offer) {
        double discount = cart.getTotalAmount()* offer.getDiscountValue()/100;

        return  Math.min(discount, cart.getTotalAmount());
    }
}
