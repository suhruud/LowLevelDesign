package Amazon.user;

import Amazon.payment.method.PaymentMethod;

import java.util.List;

public class Account {
    private String username;
    private String password;
    private String mobileNumber;
    private List<Address> addressList;
    private List<PaymentMethod> paymentMethods;
}
