public interface DiscountStrategy {
    double calculate(Cart cart, Offer offer);
}
