package Restaurant.Observer;

import Restaurant.OrderItem;
import Restaurant.Staff;

public class Waiter extends Staff implements OrderObserver{

    public Waiter(String id, String name) {
        super(id, name);
    }

    @Override
    public void update(OrderItem item) {
        System.out.println("Waiter " + this.name + " notified: OrderItem " + item.item + " is now " + item.state);
    }
}
