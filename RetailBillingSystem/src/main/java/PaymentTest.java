
import model.*;

public class PaymentTest {

    public static void main(String[] args) {

        double billAmount = 2422.50;

        Payment upi = new UPIPayment(billAmount);
        Payment card = new CardPayment(billAmount);
        Payment cash = new CashPayment(billAmount);

        upi.displayPaymentDetails();

        card.displayPaymentDetails();

        cash.displayPaymentDetails();
    }
}
