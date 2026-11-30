public class ParkingSpot {

    private int spotId;
    private boolean isEmpty;
    private VehicleType vehicleType;

    public ParkingSpot(int spotId, boolean isEmpty, VehicleType vehicleType) {
        this.spotId = spotId;
        this.isEmpty = isEmpty;
        this.vehicleType = vehicleType;
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty(boolean empty) {
        isEmpty = empty;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getSpotId() {
        return spotId;
    }

    public void setSpotId(int spotId) {
        this.spotId = spotId;
    }

}
