package Amazon.user;

public class Member extends Customer {
    Account account;

    public void checkout() {
        cart.checkout();
    }
}
