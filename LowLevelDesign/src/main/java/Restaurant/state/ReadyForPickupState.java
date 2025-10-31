package Restaurant.state;

import Restaurant.OrderItem;
import Restaurant.OrderStatus;

public class ReadyForPickupState implements OrderItemState {
    @Override
    public void next(OrderItem context) {
        context.notifyObservers();
    }

    @Override
    public void prev(OrderItem context) {
            context.setState(new PreparingState());
    }

    @Override
    public OrderStatus getStatus() {
        return OrderStatus.READY_FOR_PICKUP;
    }
}
