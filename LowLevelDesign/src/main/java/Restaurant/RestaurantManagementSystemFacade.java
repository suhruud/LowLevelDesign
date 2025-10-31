package Restaurant;

import Restaurant.Bill.*;
import Restaurant.Observer.Waiter;
import jdk.jshell.spi.ExecutionControl.NotImplementedException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class RestaurantManagementSystemFacade {

    private static RestaurantManagementSystemFacade instance;
    private final Restaurant restaurant = Restaurant.getInstance();
    private final AtomicInteger orderIdCounter;
    private final Map<Integer, Order> orders;

    private RestaurantManagementSystemFacade() {
        this.orderIdCounter = new AtomicInteger(1);
        this.orders = new HashMap<>();
    }

    public static synchronized RestaurantManagementSystemFacade getInstance() {
        if (instance == null) {
            instance = new RestaurantManagementSystemFacade();
        }
        return instance;
    }


    public Bill generateBill(int orderId) {
        Order order = orders.get(orderId);

        BillComponent billComponent = new BaseBill(order);
        billComponent = new ServiceChargeDecorator(billComponent, 0.1); // 10% service charge
        billComponent = new TaxRateDecorator(billComponent, 0.07); // 7% tax
        return new Bill(billComponent);
    }

    public Order takeOrder(int tableId, String waiterId, List<String> menuItemIds) {
        Waiter waiter = restaurant.getWaiter(waiterId);
        if (waiter == null) {
            throw new IllegalArgumentException("Invalid waiter ID.");
        }
        // For simplicity, we get the first available chef.
        Chef chef = restaurant.getChefs().stream().findFirst()
                .orElseThrow(() -> new IllegalStateException("No chefs available."));

        Order order = new Order(orderIdCounter.getAndIncrement(), tableId);
        for (String itemId : menuItemIds) {
            MenuItem menuItem = restaurant.getCatalogue().getItem(itemId);
            OrderItem orderItem = new OrderItem(menuItem, order);

            orderItem.addObserver(waiter);
            order.addItem(orderItem);
        }

        return order;
    }

    public void markItemsAsReady(int orderId) throws NotImplementedException {
        Order order = orders.get(orderId);
        System.out.println("\nChef has finished preparing order " + order.getOrderId());

        order.getItems().forEach(item -> { // Preparing -> ReadyForPickup -> Notifies Observer (Waiter)
            item.nextState();
            item.nextState();
        });
    }
}
