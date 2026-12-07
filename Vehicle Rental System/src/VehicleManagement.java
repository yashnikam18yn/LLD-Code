import java.util.ArrayList;
import java.util.List;

public class VehicleManagement {

    private final List<Vehicle> availableVehicles;

    public VehicleManagement() {
        this.availableVehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        availableVehicles.add(vehicle);
    }

    public List<Vehicle> getAllVehicles(){
        return availableVehicles;
    }
}