public class Entry {

    private final ParkingSpotController parkingSpotController;
    private int ticketCounter = 1;

    public Entry(ParkingSpotController parkingSpotController) {
        this.parkingSpotController = parkingSpotController;
    }

    // Generate ticket
    public ParkingTicket vehicleEntry(Vehicle vehicle) {

        ParkingSpot spot =
                parkingSpotController.findAvailableSpot(vehicle);

        if (spot == null) {
            System.out.println("No parking spot available!");
            return null;
        }

        parkingSpotController.parkVehicle(vehicle);

        ParkingTicket ticket =
                new ParkingTicket(ticketCounter++, spot.getSpotId());

        return ticket;
    }
}