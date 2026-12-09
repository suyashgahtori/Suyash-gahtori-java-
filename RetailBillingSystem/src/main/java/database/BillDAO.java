
package database;

import model.Bill;
import model.Cart;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BillDAO {

    public boolean saveBill(Bill bill) {

        String billQuery =
                "INSERT INTO bills (customer_id, subtotal, " +
                        "discount_amount, coupon_used, final_amount, status) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        String itemQuery =
                "INSERT INTO bill_items (bill_id, product_id, quantity, unit_price) " +
                        "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Start transaction
            con.setAutoCommit(false);

            try {
                double finalAmount = bill.getFinalAmount();
                double totalDiscount =
                        bill.getSubtotal() - finalAmount;
                int savedBillId;

                try (PreparedStatement ps = con.prepareStatement(
                        billQuery, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, bill.getCustomer().getCustomerId());
                    ps.setDouble(2, bill.getSubtotal());
                    ps.setDouble(3, totalDiscount);
                    ps.setBoolean(4, bill.isCouponApplied());
                    ps.setDouble(5, finalAmount);
                    ps.setString(6, "PENDING");

                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Saving the bill did not return a bill ID.");
                        }
                        savedBillId = keys.getInt(1);
                    }
                }

                try (PreparedStatement ps = con.prepareStatement(itemQuery)) {

                    Cart cart = bill.getCart();

                    for (int i = 0; i < cart.getItemCount(); i++) {

                        ps.setInt(1, savedBillId);
                        ps.setInt(2, cart.getProduct(i).getProductId());
                        ps.setInt(3, cart.getQuantity(i));
                        ps.setDouble(4, cart.getProduct(i).getPrice());

                        ps.addBatch();
                    }

                    ps.executeBatch();
                }

                con.commit();
                bill.setBillId(savedBillId);

                System.out.println("Bill and bill items saved successfully!");
                return true;

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Bill saving failed. Transaction rolled back.");
                e.printStackTrace();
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
