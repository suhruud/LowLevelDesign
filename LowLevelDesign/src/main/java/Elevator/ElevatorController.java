package Elevator;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ElevatorController {
    List<Elevator> elevators;
    ElevatorScheduler scheduler;

    public ElevatorController(ElevatorScheduler scheduler) {
        this.scheduler = scheduler;
    }

    public ElevatorController(int elevatorsCount, ElevatorScheduler scheduler) {
        this(scheduler);
        elevators = new ArrayList<>();
        for (int i = 0; i < elevatorsCount; i++) {
            elevators.add(new Elevator(UUID.randomUUID().toString(), 10, 0));
        }
    }

    public void pickRequest(ElevatorRequest request) {
        var targetElevator = scheduler.schedule(request, elevators);
        targetElevator.ifPresent((elevator) -> elevator.setPickFloors(request.floor));
    }

    public void dropRequest(Elevator elevator, int floor) {
        elevator.setDropFloors(floor);
    }
}
