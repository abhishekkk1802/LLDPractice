public class ParkingFeeStrategyFactory {

    public static ParkingFeeStrategy create(FeeType type) {

        return switch (type) {
            case HOURLY -> new HourlyFeeStrategy();
            case FLAT_RATE -> new FlatFeeStrategy();
            default -> throw new IllegalArgumentException();
        };
    }
}