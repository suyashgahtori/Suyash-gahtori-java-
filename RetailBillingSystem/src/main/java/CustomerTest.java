
import database.CustomerDAO;
import model.Customer;
import model.PremiumCustomer;

public class CustomerTest {

    public static void main(String[] args) {

        Customer customer = new PremiumCustomer(2, "Amit");

        CustomerDAO dao = new CustomerDAO();

        if (dao.saveCustomer(customer)) {
            System.out.println("Customer saved successfully!");
        } else {
            System.out.println("Customer could not be saved.");
        }
    }
}
