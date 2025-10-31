package Amazon.shipment;

import Amazon.order.Order;

import java.time.LocalDateTime;
import java.util.List;

public class Shipment {
    LocalDateTime createdAt;
    LocalDateTime expectedAt;
    String shipmentMethod;

    Order order;
    List<ShipmentLog> logs;

    public void addShipmentLog(ShipmentLog log){
        logs.add(log);
    }
}
