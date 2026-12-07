import java.time.LocalDateTime;
import java.util.List;

public class BookingService {

    private VehicleManagement vehicleManagement;
    private int bookingCounter = 1;

    public BookingService(VehicleManagement vehicleManagement) {
        this.vehicleManagement = vehicleManagement;
    }

    public Book booking(
            Customer customer,
            VehicleType vehicleType,
            LocalDateTime pickUp,
            LocalDateTime returnTime) {

        List<Vehicle> vehicles = vehicleManagement.getAllVehicles();

        for (Vehicle vhe : vehicles) {

            if (vhe.getVehicleType() == vehicleType &&
                    vhe.getVehicleStatus() == VehicleStatus.AVAILABLE) {

                Book confirm = new Book(
                        bookingCounter++,
                        customer,
                        BookingStatus.CONFIRMED,
                        vhe,
                        pickUp,
                        returnTime
                );

                vhe.setVehicleStatus(VehicleStatus.BOOKED);

                return confirm;
            }
        }

        throw new RuntimeException("No vehicle available");
    }
}