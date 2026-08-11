public class FlatFeeStrategy implements ParkingFeeStrategy{

    @Override
    public double calculateFee(ParkingTicket ticket) {
        return 20.0;
    }
}
