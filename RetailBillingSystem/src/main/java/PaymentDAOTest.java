
import database.BillDAO;
import database.PaymentDAO;

import model.*;

public class PaymentDAOTest {

    public static void main(String[] args) {

        // Customer must already exist in MySQL
        Customer customer =
                new PremiumCustomer(1, "Rahul");

        Product keyboard =
                new Product(101, "Keyboard", 1200, 5);

        Product mouse =
                new Product(102, "Mouse", 600, 10);

        Cart cart = new Cart();

        cart.addProduct(keyboard, 2);
        cart.addProduct(mouse, 1);

        Bill bill = new Bill(customer, cart);

        bill.applyCoupon();

        // Save bill first
        BillDAO billDAO = new BillDAO();

        if (!billDAO.saveBill(bill)) {
            System.out.println("Bill creation failed.");
            return;
        }

        // Select UPI payment
        Payment payment =
                new UPIPayment(bill.getFinalAmount());

        // Process payment and deduct stock
        PaymentDAO paymentDAO = new PaymentDAO();

        if (paymentDAO.savePayment(bill, payment)) {

            Receipt receipt = new ReceiptPrinter();

            receipt.generateReceipt(bill, payment);
        }
    }
}
