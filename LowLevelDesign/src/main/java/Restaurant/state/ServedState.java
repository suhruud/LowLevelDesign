package Restaurant.state;


import Restaurant.OrderItem;
import Restaurant.OrderStatus;

public class ServedState implements OrderItemState {
    @Override
    public void next(OrderItem item) {
        System.out.println("This is the final state.");
    }

    @Override
    public void prev(OrderItem item) {
        System.out.println("Cannot revert a served item.");
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.SERVED;
    }
}

