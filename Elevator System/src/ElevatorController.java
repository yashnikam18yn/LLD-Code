import java.util.List;

public class ElevatorController {

    private List<Elevator> elevators;
    private List<Floors> floors;

    public ElevatorController(List<Elevator> elevators,
                              List<Floors> floors) {
        this.elevators = elevators;
        this.floors = floors;
    }

    public void requestHandle(int source, int destination) {
        //source and destionation should not be the same
        if(source == destination){
            throw new RuntimeException("Source and destination can not be the same");
        }

        //find elevator
        Elevator selectedElevator = findElvator(source);

        //create a request
        Request request = new Request(source, destination);

        //Process Request
        processRequest(selectedElevator, request);


    }

    private void processRequest(Elevator elevator, Request request){
        System.out.println("Elevator Selected"+ elevator.getElevatorId());

        //move elevator to passenger selected floor
        elevator.moveToFloor(request.getDestination());


    }

    private Elevator findElvator(int source) {
        for (Elevator elevator : elevators) {
            // Odd elevator handles odd source floors.
            // Even elevator handles even source floors.
            if (elevator.getElevatorId() % 2 == source % 2) {
                return elevator;
            }
        }

        return null;
    }
}