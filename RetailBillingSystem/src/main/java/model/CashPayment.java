package model;

public class CashPayment extends Payment {

    public CashPayment(double billAmount) {
        super(billAmount);
    }

    @Override
    public double calculateFee() {
        return 50;
    }

    @Override
    public String getPaymentType() {
        return "Cash on Delivery";
    }
}

