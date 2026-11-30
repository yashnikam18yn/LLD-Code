
import java.util.ArrayList;
import java.util.List;

public class ParkingSpotController {

    private List<ParkingSpot> spotList;

    public ParkingSpotController() {
        this.spotList = new ArrayList<>();
    }

    // Add parking spot
    public void addParkingSpot(ParkingSpot spot) {
        spotList.add(spot);
    }

    // Find available spot
    public ParkingSpot findAvailableSpot(Vehicle vehicle) {

        for (ParkingSpot spot : spotList) {

            if (spot.isEmpty()
                    && spot.getVehicleType() == vehicle.getVehicleType()) {
                return spot;
            }
        }

        return null;
    }

    // Park vehicle and return allocated spot
    public ParkingSpot parkVehicle(Vehicle vehicle) {

        ParkingSpot spot = findAvailableSpot(vehicle);

        if (spot == null) {
            return null;
        }

        spot.setEmpty(false);
        return spot;
    }

    // Remove vehicle
    public boolean removeVehicle(ParkingSpot spot) {

        if (spot == null || spot.isEmpty()) {
            return false;
        }

        spot.setEmpty(true);
        return true;
    }

    // Find spot using spot ID
    public ParkingSpot getSpotById(int spotId) {

        for (ParkingSpot spot : spotList) {

            if (spot.getSpotId() == spotId) {
                return spot;
            }
        }

        return null;
    }
}
