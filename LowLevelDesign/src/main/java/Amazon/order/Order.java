package Amazon.order;

import Amazon.payment.Payment;
import Amazon.shipment.Shipment;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    String id;
    LocalDateTime createdAt;
    OrderStatus status;
    List<OrderLog> orderLogs;
    Shipment shipment;
    Payment payment;

    public void addOrderEvent(OrderLog logs){
        orderLogs.add(logs);
    }

    public void makePayment(){

    }

    private void createShipment(){

    }


    public boolean sendForShipment(){
        return false;
    }


}
