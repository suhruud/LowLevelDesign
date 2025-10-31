package Restaurant;

import java.time.LocalDateTime;

public class Reservation {
    User CreatedBy;
    int Capacity;
    LocalDateTime CreatedForTime;
    ReservationStatus Status;

    public Reservation(int capacity, LocalDateTime createdForTime) {
    }
}
