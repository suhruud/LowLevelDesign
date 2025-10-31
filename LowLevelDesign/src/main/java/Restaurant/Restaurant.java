package Restaurant;

import Restaurant.Observer.Waiter;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Restaurant {

    private static final Restaurant INSTANCE = new Restaurant();
    private final Map<String, Waiter> waiters = new HashMap<>();
    private final Map<String, Chef> chefs = new HashMap<>();
    private final Catalogue catalogue = new Catalogue();


    public static Restaurant getInstance() {
        return INSTANCE;
    }

    public Reservation reserve(int capacity, LocalDateTime dateTime) {
        // Logic to check availability and create a reservation
        return new Reservation(capacity, dateTime);
    }

//    public Order placeOrder(User user, int tableNumber) {
//        return new Order(user, tableNumber);
//    }

    public OrderStatus trackOrder(Order order) {
        return order.status;
    }

    public PaymentStatus payBill(Order order) {
        // Logic to process payment
        return PaymentStatus.COMPLETED;
    }

    public boolean updateOrderStatus(Order order, OrderStatus newStatus) {
        order.status = newStatus;
        return true;
    }

    public List<Waiter> getWaiters() {
        return waiters.values().stream().toList();
    }

    public Waiter getWaiter(String id) { return waiters.get(id); }

    public Chef getChef(String id) { return chefs.get(id); }

    public List<Chef> getChefs() {
        return chefs.values().stream().toList();
    }

    public Catalogue getCatalogue() {
        return catalogue;
    }

}
