package Restaurant;

import Restaurant.Observer.OrderObserver;
import Restaurant.state.OrderItemState;
import Restaurant.state.OrderPlacedState;

import java.util.ArrayList;
import java.util.List;

public class OrderItem {
    MenuItem item;
    Order order;
    OrderItemState state;
    List<OrderObserver> observers = new ArrayList<>();


    public OrderItem(MenuItem menuItem, Order order) {
        this.item = menuItem;
        this.order = order;
        this.state = new OrderPlacedState();
    }

    public void setState(OrderItemState state) {
        this.state = state;
    }

    public void nextState() {
        state.next(this);
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(this);
        }
    }
}
