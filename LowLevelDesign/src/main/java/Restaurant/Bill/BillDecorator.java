package Restaurant.Bill;

public abstract class BillDecorator implements  BillComponent{
    private BillComponent wrapped;

    public BillDecorator(BillComponent wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public double calculateTotal() {
        return wrapped.calculateTotal();
    }
}
