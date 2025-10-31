package Atm;

public class IdleState implements AtmState{

    @Override
    public void insertCard(Atm atm, Card card) {
        atm.setCard(card);
        atm.setState(new HasCardState());
    }

    @Override
    public void ejectCard(Atm atm) {
        System.out.println("Cannot eject card. No card inserted.");
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        System.out.println("Cannot enter PIN. No card inserted.");
    }

    @Override
    public void selectOperation(Atm atm, OperationType operation, int... args) {
        System.out.println("Cannot select operation. No card inserted.");
    }
}
