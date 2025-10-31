package ParkingLot;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.List;


enum TicketStatus {
    PAID, ACTIVE
}

enum VehicleType {
    MOTORBIKE, CAR, TRUCK
}

enum ParkingSlotType {
    COMPACT, LARGE
}


/*
parking lot is singleton class
 */
public class ParkingLot {

    private static final ParkingLot parkingLot = new ParkingLot();
    long maxCapacity;
    List<ParkingFloor> parkingFloors;

    private ParkingLot() {
    }

    static ParkingLot getInstance() {
        return parkingLot;
    }


    public ParkingTicket addVehicle(Vehicle vehicle) throws ParkingFullException {
        if (isCapacityNotAvailable()) {
            throw new ParkingFullException("parking capacity full!");
        }

        var slot = getParkingSlot(vehicle);
        if (slot == null) {
            throw new ParkingFullException("No available slot for vehicle type: " + vehicle.type);
        }

        var ticket = new ParkingTicket(UUID.randomUUID().toString(), LocalDateTime.now(), TicketStatus.ACTIVE, vehicle, slot);
        saveToDB(ticket);

        vehicle.setTicket(ticket);
        return ticket;
    }

    private void saveToDB(ParkingTicket ticket) {

    }

    private ParkingSlot getParkingSlot(Vehicle vehicle) {
        for (ParkingFloor floor : parkingFloors) {
            var slot = floor.assignSlotToVehicle(vehicle, getSlotType(vehicle.type));
            if (slot != null) {
                return slot;
            }
        }
        return null;
    }

    public void setMaxCapacity(long maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    private boolean isCapacityNotAvailable() {
        return getCurrentOccupancy() >= maxCapacity;
    }

    private long getCurrentOccupancy() {
        long currentOccupancy = 0;
        for (ParkingFloor floor : parkingFloors) {
            for (List<ParkingSlot> slots : floor.slots.values()) {
                currentOccupancy += slots.stream().filter(s -> !s.isFree()).count();
            }
        }
        return currentOccupancy;
    }

    public ParkingSlotType getSlotType(VehicleType type) {
        return switch (type) {
            case MOTORBIKE, CAR -> ParkingSlotType.COMPACT;
            case VehicleType.TRUCK -> ParkingSlotType.LARGE;
            default -> throw new IllegalArgumentException("Unknown vehicle type: " + type);
        };
    }

    public double checkOutVehicle(ParkingTicket ticket, Vehicle vehicle) {
        ticket.slot.removeVehicle();
        ticket.setExitTime(LocalDateTime.now());
        return ChargeCalculator.calculateCharge(ticket);

    }

    public void OnPaymentSuccess(ParkingTicket ticket) {
        ticket.status = TicketStatus.PAID;
    }
}

/***
 * vague implementation of charge calculation
 * assuming a flat rate of 10.0 per hour
 */
class ChargeCalculator {
    public static double calculateCharge(ParkingTicket ticket) {
        long hours = Duration.between(ticket.entryTime, ticket.exitTime).toHours();
        return hours * 10.0;
    }
}

class ParkingTicket {
    LocalDateTime entryTime;
    LocalDateTime exitTime;
    String ticketId;
    TicketStatus status;
    Vehicle vehicle;
    ParkingSlot slot;


    public ParkingTicket(String ticketId, LocalDateTime entryTime, TicketStatus status, Vehicle vehicle, ParkingSlot slot) {
        this.ticketId = ticketId;
        this.entryTime = entryTime;
        this.status = status;
        this.vehicle = vehicle;
        this.slot = slot;
    }


    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
}

abstract class Vehicle {
    String licencePlate;
    VehicleType type;
    ParkingTicket ticket;


    public Vehicle(String licencePlate, VehicleType type) {
        this.licencePlate = licencePlate;
        this.type = type;
    }

    public void setTicket(ParkingTicket ticket) {
        this.ticket = ticket;
    }
}

class Car extends Vehicle {
    public Car(String licencePlate) {
        super(licencePlate, VehicleType.CAR);
    }
}

class Truck extends Vehicle {
    public Truck(String licencePlate) {
        super(licencePlate, VehicleType.TRUCK);
    }
}


abstract class ParkingSlot {
    ParkingSlotType type;
    String slotId;
    Vehicle vehicle;
    boolean isFree = true;

    public ParkingSlot(ParkingSlotType type, String slotId) {
        this.type = type;
        this.slotId = slotId;
    }

    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        isFree = false;
    }

    public void removeVehicle() {
        this.vehicle = null;
        isFree = true;
    }

    public boolean isFree() {
        return isFree;
    }

    abstract public boolean canFitVehicle(Vehicle vehicle);
}

class CompactSlot extends ParkingSlot {
    public CompactSlot(String slotId) {
        super(ParkingSlotType.COMPACT, slotId);
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.type == VehicleType.MOTORBIKE || vehicle.type == VehicleType.CAR;
    }
}

class ParkingFloor {
    String floorId;
    Map<ParkingSlotType, List<ParkingSlot>> slots;
    DisplayBoard board;

    public ParkingFloor(String floorId) {
        this.floorId = floorId;
        this.slots = new HashMap<>();
    }

    public ParkingSlot assignSlotToVehicle(Vehicle vehicle, ParkingSlotType type) {
        var slotsOfType = slots.get(type);
        for (ParkingSlot slot : slotsOfType) {
            if (slot.isFree() && slot.canFitVehicle(vehicle)) {
                slot.assignVehicle(vehicle);
                updateDisplayBoard();
                return slot;
            }
        }

        return null;
    }

    private void updateDisplayBoard() {
        Map<ParkingSlotType, Integer> updatedDisplay = new HashMap<>();
        for (var entry : slots.entrySet()) {
            var freeSpots = entry.getValue().stream().mapToInt((slot) -> slot.isFree() ? 1 : 0).sum();
            updatedDisplay.put(entry.getKey(), freeSpots);
            board.updateDisplay(updatedDisplay);
        }
    }

}

class DisplayBoard {
    Map<ParkingSlotType, Integer> board;

    public void updateDisplay(Map<ParkingSlotType, Integer> board) {
        this.board = board;
    }
}