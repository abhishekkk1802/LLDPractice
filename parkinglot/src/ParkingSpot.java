public class ParkingSpot {
    private String spotId;
    private boolean isOccupied;
    private final ParkingSpotType parkingSpotType;
    private Vehicle vehicle;

    public ParkingSpot(String spotId, ParkingSpotType parkingSpotType){
        this.spotId = spotId;
        this.parkingSpotType = parkingSpotType;
        this.isOccupied = false;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public void park(Vehicle vehicle){
        this.isOccupied = true;
        this.vehicle = vehicle;
    }

    public void release(){
        this.vehicle = null;
        this.isOccupied = false;
    }
}
