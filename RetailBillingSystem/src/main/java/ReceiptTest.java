
import model.*;

public class ReceiptTest {

    public static void main(String[] args) {

        Customer customer = new PremiumCustomer(4, "Aman");

        Product keyboard = new Product(101, "Keyboard", 1200, 5);

        Cart cart = new Cart();
        cart.addProduct(keyboard, 2);

        Bill bill = new Bill(customer, cart);

        bill.applyCoupon();

        Payment payment = new UPIPayment(bill.getFinalAmount());

        Receipt receipt = new ReceiptPrinter();

        receipt.generateReceipt(bill, payment);
    }
}
