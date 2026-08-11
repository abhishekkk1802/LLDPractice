import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ParkingLot {
    private String lotId;
    private List<ParkingFloor> floors;
    private List<EntryGate> entryGates;
    private Map<String, ParkingTicket> activeTickets;
    private final ParkingFeeStrategy feeStrategy;

    public ParkingLot(ParkingFeeStrategy parkingFeeStrategy) {
        this.feeStrategy = parkingFeeStrategy;
    }

    public ParkingTicket park(Vehicle vehicle) {
        ParkingSpot availableSpot = null;

        for(ParkingFloor floor: floors){
            availableSpot = floor.findAvailableSpot(vehicle);

            if (availableSpot!=null){
                break;
            }
        }

        if(availableSpot == null){
            throw new RuntimeException("No parking spot available");
        }

        availableSpot.park(vehicle);

        String ticketId = UUID.randomUUID().toString();

        ParkingTicket ticket = new ParkingTicket(
                ticketId,
                vehicle,
                availableSpot,
                LocalDateTime.now()
        );


        activeTickets.put(ticketId,ticket);

        return ticket;
    }

    public double exit(String ticketId){
        ParkingTicket ticket = activeTickets.get(ticketId);
        if(ticket==null){
            throw new IllegalArgumentException("Invalid Ticket");
        }

        if(ticket.getTicketStatus()==TicketStatus.Closed){
            throw new IllegalStateException("Already Closed");
        }

        LocalDateTime exitTime = LocalDateTime.now();
        ticket.setExitTime(exitTime);

        double fee = feeStrategy.calculateFee(ticket);

        ParkingSpot spot = ticket.getParkingSpot();
        spot.release();
        ticket.setTicketStatus(TicketStatus.Closed);
        activeTickets.remove(ticketId);

        return fee;
    }

}
