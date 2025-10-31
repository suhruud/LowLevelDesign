package Restaurant.Bill;

import Restaurant.Order;

public class BaseBill implements BillComponent{
    private Order order;

    public BaseBill(Order order) {
        this.order = order;
    }

    @Override
    public double calculateTotal() {
        return order.calculateTotal();
    }

}
