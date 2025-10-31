package Atm;

public class AuthenticatedState implements AtmState {
    @Override
    public void insertCard(Atm atm, Card card) {
        System.out.println("Card already inserted and authenticated.");
    }

    @Override
    public void ejectCard(Atm atm) {
        System.out.println("Ejecting card.");
        atm.setCard(null);
        atm.setState(new IdleState());
    }

    @Override
    public void enterPin(Atm atm, String pin) {
        System.out.println("Already authenticated.");
    }

    @Override
    public void selectOperation(Atm atm, OperationType operation, int... args) {
        switch (operation) {
            case CHECK_BALANCE:
                atm.getAccountBalance();
                break;

            case WITHDRAW_CASH:
                if (args.length == 0 || args[0] <= 0) {
                    System.out.println("Error: Invalid withdrawal amount specified.");
                    break;
                }
                int amountToWithdraw = args[0];

                double accountBalance = atm.getAccountBalance();

                if (amountToWithdraw > accountBalance) {
                    System.out.println("Error: Insufficient balance.");
                    break;
                }

                System.out.println("Processing withdrawal for $" + amountToWithdraw);
                // Delegate the complex withdrawal logic to the ATM's dedicated method
                atm.withdrawCash(amountToWithdraw);
                break;

            case DEPOSIT_CASH:
                if (args.length == 0 || args[0] <= 0) {
                    System.out.println("Error: Invalid withdrawal amount specified.");
                    break;
                }
                int amountToDeposit = args[0];
                System.out.println("Processing deposit for $" + amountToDeposit);
                atm.depositCash(amountToDeposit);
                break;

            default:
                System.out.println("Error: Invalid operation selected.");
                break;
        }

        // End the session after one transaction
        System.out.println("Transaction complete.");
        ejectCard(atm);
    }
}
