import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        System.out.println("-------Car Rental System----------");
        Customer customer1 = new Customer(1, "Yash");
        Customer customer2 = new Customer(2, "Om");

        Vehicle bullet = new Vehicle(1, VehicleType.BIKE, "bullet", "350");
        Vehicle bmw = new Vehicle(2, VehicleType.CAR, "BMW", "X4");
        Vehicle hunter = new Vehicle(3, VehicleType.BIKE, "Hunter", "450");

        VehicleManagement vehicleManagement = new VehicleManagement();
        vehicleManagement.addVehicle(bullet);
        vehicleManagement.addVehicle(bmw);
        vehicleManagement.addVehicle(hunter);

        BookingService bookingService = new BookingService(vehicleManagement);

        LocalDateTime pickup = LocalDateTime.now();
        LocalDateTime returnDate = pickup.plusDays(3);

        Book booking = bookingService.booking(
                customer1,
                VehicleType.CAR,
                pickup,
                returnDate
        );

        try {
            Book booking2 = bookingService.booking(
                    customer2,
                    VehicleType.CAR,
                    pickup,
                    returnDate
            );
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }



        System.out.println("Booking ID: " + booking.getBookId());
        System.out.println("Customer: " + booking.getCustomer().getCustomerName());
        System.out.println("Vehicle: " + booking.getVehicle().getBrand());
        System.out.println("Booking Status: " + booking.getBookingStatus());
        System.out.println("Pickup: " + booking.getPickupTime());
        System.out.println("Return: " + booking.getReturnDate());
    }
}