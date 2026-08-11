import java.util.List;

public class ParkingFloor {
    private String floorId;
    private int floorNo;
    private List<ParkingSpot> parkingSpots;

    public ParkingSpot findAvailableSpot(Vehicle vehicle){
        for (ParkingSpot spot: parkingSpots){
            if(!spot.isOccupied() && canFit(vehicle.getVehicleType(),spot.getParkingSpotType())){
                return spot;
            }
        }

        return null;
    }

    private boolean canFit(VehicleType type, ParkingSpotType spotType){
        return switch (type) {
            case MOTORCYCLE -> spotType == ParkingSpotType.LARGE
                    || spotType == ParkingSpotType.MEDIUM
                    || spotType == ParkingSpotType.SMALL;
            case CAR -> spotType == ParkingSpotType.LARGE
                    || spotType == ParkingSpotType.MEDIUM;
            case TRUCK -> spotType == ParkingSpotType.LARGE;
        };
    }
}
