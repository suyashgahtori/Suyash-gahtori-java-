
package model;

public abstract class Payment {

    protected double billAmount;

    public Payment(double billAmount) {
        this.billAmount = billAmount;
    }

    public abstract double calculateFee();

    public abstract String getPaymentType();

    public double getTotalAmount() {
        return billAmount + calculateFee();
    }

    public void displayPaymentDetails() {
        System.out.println("\n------ PAYMENT DETAILS ------");
        System.out.println("Payment Method: " + getPaymentType());
        System.out.println("Bill Amount: Rs. " + billAmount);
        System.out.println("Payment Fee: Rs. " + calculateFee());
        System.out.println("Total Payable: Rs. " + getTotalAmount());
    }
}
