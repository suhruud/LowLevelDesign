package Atm;

public interface AtmState {
    void insertCard(Atm atm, Card card);
    void ejectCard(Atm atm);
    void enterPin(Atm atm, String pin);
    void selectOperation(Atm atm, OperationType operation, int ...args);
}
