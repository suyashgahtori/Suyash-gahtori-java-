
import database.BillDAO;
import model.*;

public class BillDAOTest {

    public static void main(String[] args) {

        // Customer ID 1 must already exist in MySQL
        Customer customer = new PremiumCustomer(1, "Rahul");

        Product keyboard = new Product(101, "Keyboard", 1200, 5);
        Product mouse = new Product(102, "Mouse", 600, 10);

        Cart cart = new Cart();
        cart.addProduct(keyboard, 2);
        cart.addProduct(mouse, 1);

        Bill bill = new Bill(customer, cart);

        bill.applyCoupon();

        BillDAO dao = new BillDAO();

        if (!dao.saveBill(bill)) {
            System.exit(1);
        }
    }
}
