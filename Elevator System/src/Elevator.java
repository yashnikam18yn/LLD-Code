import java.util.List;

public class Elevator {

    private int elevatorId;
    private int currentFloor;
    private List<Request> requests;
    private ElevatorStatus elevatorStatus;

    public Elevator(int elevatorId, int currentFloor, List<Request> requests, ElevatorStatus elevatorStatus) {
        this.elevatorId = elevatorId;
        this.currentFloor = currentFloor;
        this.requests = requests;
        this.elevatorStatus = elevatorStatus;
    }

    public Elevator(){

    }

    public Elevator(int elevatorId, int currentFloor) {
        this.elevatorId = elevatorId;
        this.currentFloor = currentFloor;
    }



    public int getElevatorId() {
        return elevatorId;
    }

    public void setElevatorId(int elevatorId) {
        this.elevatorId = elevatorId;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public List<Request> getRequests() {
        return requests;
    }

    public void setRequests(List<Request> requests) {
        this.requests = requests;
    }

    public ElevatorStatus getElevatorStatus() {
        return elevatorStatus;
    }

    public void setElevatorStatus(ElevatorStatus elevatorStatus) {
        this.elevatorStatus = elevatorStatus;
    }

    public void moveToFloor(int destination) {
        if(destination > currentFloor){
            elevatorStatus = ElevatorStatus.UP;
        } else if (destination < currentFloor) {
            elevatorStatus = ElevatorStatus.DOWN;
        }else {
            elevatorStatus = ElevatorStatus.IDLE;
            return;
        }

        //actual move elevator
        while (currentFloor != destination){
            if(elevatorStatus == ElevatorStatus.UP){
                currentFloor++;
            }else if(elevatorStatus == ElevatorStatus.DOWN){
                currentFloor--;
            }

            System.out.println("Current Floor: "+ currentFloor);
        }
    }
}
