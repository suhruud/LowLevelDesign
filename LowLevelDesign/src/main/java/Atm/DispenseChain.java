package Atm;

public interface DispenseChain {

    void setNextChain(DispenseChain nextChain);
    void dispense(long amount);
    boolean canDispense(long amount);
}
