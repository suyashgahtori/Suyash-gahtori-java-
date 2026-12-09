
package database;

import model.Bill;
import model.Cart;
import model.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PaymentDAO {

    public boolean savePayment(Bill bill, Payment payment) {

        String paymentQuery =
                "INSERT INTO payments " +
                        "(bill_id, payment_type, amount, fee, payment_status) " +
                        "VALUES (?, ?, ?, ?, ?)";

        String stockQuery =
                "UPDATE products SET stock = stock - ? " +
                        "WHERE product_id = ? AND stock >= ?";

        String billQuery =
                "UPDATE bills SET status = ? WHERE bill_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                // 1. Record payment
                try (PreparedStatement ps =
                             con.prepareStatement(paymentQuery)) {

                    ps.setInt(1, bill.getBillId());
                    ps.setString(2, payment.getPaymentType());
                    ps.setDouble(3, payment.getTotalAmount());
                    ps.setDouble(4, payment.calculateFee());
                    ps.setString(5, "SUCCESS");

                    ps.executeUpdate();
                }

                // 2. Deduct stock for every cart item
                Cart cart = bill.getCart();

                try (PreparedStatement ps =
                             con.prepareStatement(stockQuery)) {

                    for (int i = 0; i < cart.getItemCount(); i++) {

                        int quantity = cart.getQuantity(i);
                        int productId =
                                cart.getProduct(i).getProductId();

                        ps.setInt(1, quantity);
                        ps.setInt(2, productId);
                        ps.setInt(3, quantity);

                        int updatedRows = ps.executeUpdate();

                        if (updatedRows == 0) {
                            throw new SQLException(
                                    "Insufficient stock for product ID: "
                                            + productId
                            );
                        }
                    }
                }

                // 3. Mark bill as paid
                try (PreparedStatement ps =
                             con.prepareStatement(billQuery)) {

                    ps.setString(1, "PAID");
                    ps.setInt(2, bill.getBillId());

                    int updatedRows = ps.executeUpdate();

                    if (updatedRows == 0) {
                        throw new SQLException("Bill not found.");
                    }
                }

                // 4. Save all changes together
                con.commit();

                System.out.println("Payment successful!");
                System.out.println("Stock updated successfully!");

                return true;

            } catch (SQLException e) {

                con.rollback();

                System.out.println(
                        "Payment failed. All database changes rolled back."
                );

                System.out.println(e.getMessage());

                return false;

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }
}
