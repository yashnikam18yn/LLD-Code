
public class Main {

    public static void main(String[] args) {

        // 1. Initialize parking spots
        ParkingSpotController spotController = new ParkingSpotController();

        ParkingSpot spot1 = new ParkingSpot(1, true, VehicleType.BIKE);
        ParkingSpot spot2 = new ParkingSpot(2, true, VehicleType.BIKE);
        ParkingSpot spot3 = new ParkingSpot(3, true, VehicleType.CAR);
        ParkingSpot spot4 = new ParkingSpot(4, true, VehicleType.CAR);

        spotController.addParkingSpot(spot1);
        spotController.addParkingSpot(spot2);
        spotController.addParkingSpot(spot3);
        spotController.addParkingSpot(spot4);

        // 2. Initialize Entry and Exit
        Entry entry = new Entry(spotController);
        Exit exit = new Exit(spotController);

        // 3. Create vehicles
        Vehicle bike = new Bike("MH09HA6227");
        Vehicle car = new Car("MH09FA2892");

        // 4. Vehicle entry
        ParkingTicket ticket = entry.vehicleEntry(bike);

        // 5. Vehicle exit
        if (ticket != null) {
            double price = exit.calculatePrice(ticket);
            System.out.println("Parking Fee: Rs. " + price);
            System.out.println("Exit Time: " + ticket.getExitTime());
        }
    }
}
