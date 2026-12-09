
import database.ProductDAO;
import model.Product;

import java.util.ArrayList;

public class ProductTest {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        ArrayList<Product> products = dao.getAllProducts();

        System.out.println("PRODUCTS FROM MYSQL");

        for (Product p : products) {
            p.displayProduct();
        }
    }
}
