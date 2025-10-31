package Restaurant;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private  int orderId;
    private  int tableId;
    List<OrderItem> items;
    LocalDateTime placedAt;
    OrderStatus status;
    User placedBy;
//    int tableNumber;

//    public Order(User placedBy, int tableNumber){
//        this.placedBy = placedBy;
//        this.placedAt = LocalDateTime.now();
//        this.status = OrderStatus.PLACED;
//        this.tableNumber = tableNumber;
//    }

    public Order(int orderId, int tableId) {
        this.orderId = orderId;
        this.tableId = tableId;
    }

    public void addItem(OrderItem item){
        items.add(item);
    }

    public double calculateTotal(){
        return items.stream().mapToDouble(i -> i.item.price).sum();
    }

    public int getOrderId() {
        return orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
