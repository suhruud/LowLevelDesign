package Restaurant.Bill;

public class ServiceChargeDecorator extends BillDecorator {

    double serviceChargeRate;

    public ServiceChargeDecorator(BillComponent wrapped, double serviceChargeRate) {
        super(wrapped);
        this.serviceChargeRate = serviceChargeRate;
    }

    @Override
    public double calculateTotal() {
        return super.calculateTotal() + serviceChargeRate;
    }
}
