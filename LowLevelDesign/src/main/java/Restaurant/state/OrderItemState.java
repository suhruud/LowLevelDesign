package Restaurant.state;

import Restaurant.OrderItem;
import Restaurant.OrderStatus;

public interface OrderItemState {
    void next(OrderItem context);
    void prev(OrderItem context);
    OrderStatus getStatus();
}
