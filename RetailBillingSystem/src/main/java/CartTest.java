
import model.Cart;
import model.Product;

public class CartTest {

    public static void main(String[] args) {

        Product keyboard = new Product(101, "Keyboard", 1200, 5);
        Product mouse = new Product(102, "Mouse", 600, 10);

        Cart cart = new Cart();

        cart.addProduct(keyboard, 2);
        cart.addProduct(mouse, 1);

        cart.displayCart();

        System.out.println("Final Subtotal: Rs. " + cart.getSubtotal());

        cart.removeProduct(102);

        cart.displayCart();
    }
}
