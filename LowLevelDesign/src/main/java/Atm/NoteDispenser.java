package Atm;

public abstract class NoteDispenser implements DispenseChain {

    private DispenseChain nextChain;
    private int numOfNotes;
    private int noteValue;

    public NoteDispenser(int numOfNotes, int noteValue) {
        this.numOfNotes = numOfNotes;
        this.noteValue = noteValue;
    }

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.nextChain = nextChain;
    }

    @Override
    public void dispense(long amount) {

        if (amount >= this.noteValue) {
            int numToDispense = Math.min((int)amount / this.noteValue, this.numOfNotes);
            int remainingAmount = (int)amount - (numToDispense * this.noteValue);

            if (numToDispense > 0) {
                System.out.println("Dispensing " + numToDispense + " x $" + this.noteValue + " note(s)");
                this.numOfNotes -= numToDispense;
            }

            if (remainingAmount > 0 && this.nextChain != null) {
                this.nextChain.dispense(remainingAmount);
            }
        } else if (this.nextChain != null) {
            this.nextChain.dispense(amount);
        }
    }

    @Override
    public boolean canDispense(long amount) {
        if (amount < 0) return false;
        if (amount == 0) return true;

        int numToUs = Math.min(numOfNotes, (int) (amount / this.noteValue));
        long remainder = amount - ((long) numToUs * this.noteValue);
        if (remainder == 0) return true;
        if(nextChain != null) {
            return nextChain.canDispense(remainder);
        }
        return false;


    }
}
