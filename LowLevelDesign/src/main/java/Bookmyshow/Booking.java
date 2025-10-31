package Bookmyshow;


import Bookmyshow.User.Person;

import java.util.List;

public class Booking {
    int bookingId;
    Show show;
    Person user;
    List<ShowSeat> seats;
    Payment payment;
    BookingStatus status;
}
