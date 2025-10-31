package Bookmyshow.User;

import Bookmyshow.Booking;
import Bookmyshow.Show;
import Bookmyshow.ShowSeat;

import java.util.List;

public class Customer extends Person {
    Account account;
    public Booking makeBooking(Show show, List<ShowSeat> seats){ return null; }
    public void cancelBooking(Booking booking){}
    public List<Booking> viewBookingHistory(){ return null; }
}
