package Bookmyshow;

import java.time.LocalDateTime;
import java.util.List;

public interface Payment {
//    int amount;
//    PaymentStatus paymentStatus;
//    String transactionId;
//    LocalDateTime createdOn;
//    List<Coupon> appliedCoupons;

    boolean processPayment(double amount);

}
