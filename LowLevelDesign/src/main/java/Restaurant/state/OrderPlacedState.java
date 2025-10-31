package Restaurant.state;

import Restaurant.OrderItem;
import Restaurant.OrderStatus;

public class OrderPlacedState implements OrderItemState {
    @Override
    public void next(OrderItem context) {
        context.setState(new PreparingState());
    }

    @Override
    public void prev(OrderItem context) {
        throw new IllegalStateException("Order is in the initial state and cannot go back.");
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PLACED;
    }
}
