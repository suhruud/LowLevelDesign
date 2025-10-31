package Elevator;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestCarScheduler implements ElevatorScheduler {

    public Optional<Elevator> schedule(ElevatorRequest request, List<Elevator> elevators) {
        // 1. Prefer IDLE elevators
        return elevators.stream()
                .filter(e -> e.direction == Direction.IDLE && !e.isFull())
                .min(Comparator.comparingInt(e -> Math.abs(e.currentFloor - request.floor)))
                .or(() -> {
                    // 2. Then same direction candidates
                    return elevators.stream()
                            .filter(e -> e.direction == request.direction && !e.isFull())
                            .min(Comparator.comparingInt(e -> Math.abs(e.currentFloor - request.floor)));
                });
    }

}
