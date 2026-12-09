
package model;

public class UPIPayment extends Payment {

    public UPIPayment(double billAmount) {
        super(billAmount);
    }

    @Override
    public double calculateFee() {
        return 0;
    }

    @Override
    public String getPaymentType() {
        return "UPI";
    }
}
