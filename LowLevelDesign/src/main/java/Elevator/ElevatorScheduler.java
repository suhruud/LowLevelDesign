package Elevator;

import java.util.List;
import java.util.Optional;

public interface ElevatorScheduler {
    Optional<Elevator> schedule(ElevatorRequest request, List<Elevator> elevators);
}
