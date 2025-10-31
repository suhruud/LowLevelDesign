package ParkingLot;

public class ParkingFullException extends Exception {
    public ParkingFullException(String parkingLotIsFull) {
        super(parkingLotIsFull);
    }
}
