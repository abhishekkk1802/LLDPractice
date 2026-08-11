public class EntryGate {
    private String gateId;
    private final ParkingLot parkingLot;

    public EntryGate(String gateId,ParkingLot parkingLot){
        this.gateId = gateId;
        this.parkingLot = parkingLot;
    }

    public ParkingTicket issueTicket(Vehicle vehicle){
        return parkingLot.park(vehicle);
    }
}
