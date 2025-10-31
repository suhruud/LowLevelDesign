package Restaurant.Bill;

public class TaxRateDecorator extends BillDecorator{

    private final double taxRate;

    public TaxRateDecorator(BillComponent wrapped, double taxRate) {
        super(wrapped);
        this.taxRate = taxRate;
    }

    @Override
    public double calculateTotal() {
        return super.calculateTotal() * (1 + taxRate);
    }
}
