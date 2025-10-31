package Atm;

public class HasCardState implements AtmState {
    @Override
    public void insertCard(Atm atm, Card card) {
        System.out.println("Card already inserted.");
    }

    @Override
    public void ejectCard(Atm atm) {
        System.out.println("Ejecting card.");
        atm.setCard(null);
        atm.setState(new IdleState());
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        System.out.println("Authenticating PIN...");
        boolean isAuthenticated = atm.authenticate(pin);;

        if (isAuthenticated) {
            System.out.println("Authentication successful.");
            atm.setState(new AuthenticatedState());
        } else {
            System.out.println("Authentication failed: Incorrect PIN.");
            ejectCard(atm);
        }
    }

    @Override
    public void selectOperation(Atm atm, OperationType operation, int... args) {
        System.out.println("Cannot select operation. PIN not entered.");
    }
}
