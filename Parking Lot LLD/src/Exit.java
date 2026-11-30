
import java.time.LocalDateTime;
import java.time.Duration;

public class Exit {

    private ParkingSpotController spotController;

    public Exit(ParkingSpotController spotController) {
        this.spotController = spotController;
    }

    public double calculatePrice(ParkingTicket parkingTicket) {

        // 1. Capture exit time
        LocalDateTime exitTime = LocalDateTime.now();

        // 2. Get entry time
        LocalDateTime entryTime = parkingTicket.getEntryTime();

        // 3. Calculate total parking minutes
        long minutes = Duration.between(entryTime, exitTime).toMinutes();

        // 4. Convert minutes into billable hours
        long hours = (long) Math.ceil(minutes / 60.0);

        // 5. Minimum charge of one hour
        hours = Math.max(1, hours);

        // 6. Store exit time in ticket
        parkingTicket.setExitTime(exitTime);

        // 7. Calculate amount
        double amount = hours * 10.0;

        // 8. Find the parking spot
        ParkingSpot spot = spotController.getSpotById(
                parkingTicket.getSpot()
        );

        // 9. Release parking spot
        boolean released = spotController.removeVehicle(spot);

        if (!released) {
            throw new IllegalStateException("Unable to release parking spot");
        }

        return amount;
    }
}
