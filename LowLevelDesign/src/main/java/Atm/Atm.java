package Atm;

public class Atm {
    private String atmId;
    private String location;

    private Dispenser dispenser;
    private AtmState state = new IdleState();
    private Card card;
    private final BankingService bankingService = new BankingService();

    public Atm() {
    }

    public void setCard(Card card) {
        this.card = card;
        this.setState(new HasCardState());
    }

    public void setState(AtmState state) {
        this.state = state;
    }

    public boolean authenticate(String pin) {
        return bankingService.authenticate(card, pin);
    }


    public void withdrawCash(int amountToWithdraw) {
        dispenser.dispense(amountToWithdraw);
    }

    public void depositCash(int amountToDeposit) {

    }

    public double getAccountBalance() {
        return bankingService.getAccountBalance(card);
    }

    public void enterPin(String pin) {
        state.enterPin(this, pin);
    }

    public void selectOperation(OperationType op, int... args) { state.selectOperation(this, op, args); }
}
