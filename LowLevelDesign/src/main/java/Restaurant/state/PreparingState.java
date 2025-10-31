package Restaurant.state;

import Restaurant.OrderItem;
import Restaurant.OrderStatus;

public class PreparingState implements OrderItemState {
    @Override
    public void next(OrderItem context) {
        context.setState(new ReadyForPickupState());
    }

    @Override
    public void prev(OrderItem context) {
        context.setState(new OrderPlacedState());
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.PREPARING;
    }
}
