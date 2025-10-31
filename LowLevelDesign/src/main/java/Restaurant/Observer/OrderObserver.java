package Restaurant.Observer;

import Restaurant.OrderItem;

public interface OrderObserver {
    void update(OrderItem item);
}
