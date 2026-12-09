
package model;

public class ReceiptPrinter implements Receipt {

    @Override
    public void generateReceipt(Bill bill, Payment payment) {

        System.out.println("\n");
        System.out.println("================================");
        System.out.println("       RETAIL STORE RECEIPT");
        System.out.println("================================");

        System.out.println("Bill ID: " + bill.getBillId());
        System.out.println("Customer: " + bill.getCustomer().getName());
        System.out.println("Customer Type: " +
                bill.getCustomer().getCustomerType());

        System.out.println("--------------------------------");
        System.out.println("Subtotal: Rs. " + bill.getSubtotal());

        System.out.println("Customer Discount: Rs. " +
                bill.getCustomerDiscount());

        System.out.println("Coupon Discount: Rs. " +
                bill.getCouponDiscount());

        System.out.println("Bill Amount: Rs. " +
                bill.getFinalAmount());

        System.out.println("Payment Method: " +
                payment.getPaymentType());

        System.out.println("Payment Fee: Rs. " +
                payment.calculateFee());

        System.out.println("--------------------------------");

        System.out.println("TOTAL PAID: Rs. " +
                payment.getTotalAmount());

        System.out.println("================================");
        System.out.println("       THANK YOU!");
        System.out.println("================================");
    }
}
