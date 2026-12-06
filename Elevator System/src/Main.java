import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("Elevator System!");

        //create floors
        List<Floors> floors = new ArrayList<>();

        for(int i=1; i<= 10; i++){
            floors.add(new Floors(i));
        }

        //create Elevators
        List<Elevator> elevators = new ArrayList<>();

        //This handles odd floors
        elevators.add(new Elevator(1,1));

        //This elevator handle even floors
        elevators.add(new Elevator(2, 2));

        //create elevator controller
        ElevatorController elevatorController = new ElevatorController(elevators, floors);

        //passengers request
        elevatorController.requestHandle(3,8);

        elevatorController.requestHandle(5,2);

        elevatorController.requestHandle(6,3);


    }
}