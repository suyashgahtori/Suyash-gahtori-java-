
package model;

public class CardPayment extends Payment {

    public CardPayment(double billAmount) {
        super(billAmount);
    }

    @Override
    public double calculateFee() {
        return billAmount * 0.02;
    }

    @Override
    public String getPaymentType() {
        return "Credit Card";
    }
}
