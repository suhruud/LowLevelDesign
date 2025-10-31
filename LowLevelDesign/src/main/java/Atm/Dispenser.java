package Atm;

public class Dispenser {

    DispenseChain chain;

    public Dispenser(DispenseChain chain) {
        this.chain = chain;
    }

    private boolean canDispense(long amount) {
        return false;
    }

    public void dispense(long amount) {
        if (canDispense(amount)) {
            chain.dispense(amount);
        } else {
            System.out.println("Cannot dispense the requested amount");
        }
    }
}
