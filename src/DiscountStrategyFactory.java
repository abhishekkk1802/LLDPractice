public class DiscountStrategyFactory {

    DiscountStrategy getStrategy(DiscountType type){
        return switch (type) {
            case FLAT -> new FlatDiscountStrategy();
            case PERCENT -> new PercentageDiscountStrategy();
            default -> throw new IllegalArgumentException("unsupported discount");
        };
    }
}
