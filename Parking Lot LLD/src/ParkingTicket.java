import java.time.LocalDateTime;

public class ParkingTicket {

    private final int ticketId;
    private final int spot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public ParkingTicket(int ticketId, int spot) {
        this.ticketId = ticketId;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
    }

    public int getTicketId() {
        return ticketId;
    }

    public int getSpot() {
        return spot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
}