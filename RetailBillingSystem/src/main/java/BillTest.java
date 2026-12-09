import model.*;

    public class BillTest {

        public static void main(String[] args) {

            // Create premium customer
            Customer customer = new PremiumCustomer(3, "Aman");

            // Create products
            Product keyboard = new Product(101, "Keyboard", 1200, 5);
            Product mouse = new Product(102, "Mouse", 600, 10);

            // Create cart
            Cart cart = new Cart();

            cart.addProduct(keyboard, 2);
            cart.addProduct(mouse, 1);

            // Create bill
            Bill bill = new Bill(customer, cart);

            // Apply coupon
            bill.applyCoupon();

            // Display bill
            bill.displayBill();
        }
}