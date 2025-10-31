package Elevator;

import java.util.HashSet;
import java.util.Set;

public class Elevator {
    String id;
    int currentFloor;
    Direction direction;
    Set<Integer> pickFloors = new HashSet<>();
    Set<Integer> dropFloors = new HashSet<>();
    DoorSate doorState;
    private int highestFloor;
    private int lowestFloor;


    public Elevator() {
    }

    public Elevator(String id, int highestFloor, int lowestFloor) {
        this.id = id;
        this.highestFloor = highestFloor;
        this.lowestFloor = lowestFloor;
    }

    // simulation; assuming som kin of transducer is measuring weight and that data will be used by this method
    public boolean isFull() {
        return Math.random() < 0.5;
    }

    public void setPickFloors(int floor) {
        pickFloors.add(floor);
    }

    public void setDropFloors(int floor) {
        dropFloors.add(floor);
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void move() {
        if (currentFloor == highestFloor) {
            direction = Direction.DOWN;
        } else if (currentFloor == lowestFloor) {
            direction = Direction.UP;
        }

        if (direction == Direction.UP) {
            currentFloor++;
        } else {
            currentFloor--;
        }
        onFloorChange(currentFloor);
    }

    private void openDoors() {
        doorState = DoorSate.OPEN;
    }

    private void closeDoors() {
        doorState = DoorSate.CLOSED;
    }

    private void stop() {
    }

    public void onFloorChange(int currentFloor) {
        if (dropFloors.contains(currentFloor)) {
            stop();
            openDoors();
            dropFloors.remove(currentFloor);
            pickFloors.remove(currentFloor);
        } else if (pickFloors.contains(currentFloor)) {
            if (!isFull()) {
                stop();
                openDoors();
                pickFloors.remove(currentFloor);
            } else {
                notifyRequestNotProcessed();
            }
        }
    }

    private void notifyRequestNotProcessed() {
        //somehow notify the controller that the request is not processed
    }
}
