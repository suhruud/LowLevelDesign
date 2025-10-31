package Atm;

public class AtmDemo {

    public static void main(String[] args) {
        Atm atm = new Atm();
        // Perform Check Balance operation
        atm.setCard(new Card());
        atm.enterPin("1234");
        atm.selectOperation(OperationType.CHECK_BALANCE); // $1000


    }
}
