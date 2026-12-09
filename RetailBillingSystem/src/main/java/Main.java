
import database.*;
import model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductDAO productDAO = new ProductDAO();
        CustomerDAO customerDAO = new CustomerDAO();
        BillDAO billDAO = new BillDAO();
        PaymentDAO paymentDAO = new PaymentDAO();

        System.out.println("================================");
        System.out.println("     RETAIL BILLING SYSTEM");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Create New Bill");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 2) {
                System.out.println("Thank you!");
                break;
            }

            if (choice != 1) {
                System.out.println("Invalid choice.");
                continue;
            }

            // CUSTOMER DETAILS
            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.println("\n1. Regular Customer");
            System.out.println("2. Premium Customer");
            System.out.print("Select customer type: ");

            int type = sc.nextInt();
            sc.nextLine();

            Customer customer;

            if (type == 1) {
                customer = new RegularCustomer(customerId, name);
            } else if (type == 2) {
                customer = new PremiumCustomer(customerId, name);
            } else {
                System.out.println("Invalid customer type.");
                continue;
            }

            if (!customerDAO.saveCustomer(customer)) {
                System.out.println("Customer registration failed.");
                continue;
            }

            Cart cart = new Cart();
            boolean couponRequested = false;
            boolean checkoutCompleted = false;

            // BILL MENU
            while (!checkoutCompleted) {

                System.out.println("\n========== BILL MENU ==========");
                System.out.println("1. View Products");
                System.out.println("2. Add Product");
                System.out.println("3. Remove Product");
                System.out.println("4. View Cart");
                System.out.println("5. Apply Promotional Coupon");
                System.out.println("6. Checkout / Payment");
                System.out.println("7. Cancel Bill");
                System.out.print("Enter choice: ");

                int option = sc.nextInt();

                switch (option) {

                    case 1:
                        ArrayList<Product> products =
                                productDAO.getAllProducts();

                        System.out.println("\nID | Product | Price | Stock");

                        for (Product p : products) {
                            p.displayProduct();
                        }
                        break;

                    case 2:
                        System.out.print("Enter Product ID: ");
                        int productId = sc.nextInt();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        ArrayList<Product> availableProducts =
                                productDAO.getAllProducts();

                        Product selectedProduct = null;

                        for (Product p : availableProducts) {
                            if (p.getProductId() == productId) {
                                selectedProduct = p;
                                break;
                            }
                        }

                        if (selectedProduct == null) {
                            System.out.println("Product not found.");
                        } else {
                            cart.addProduct(selectedProduct, quantity);
                        }
                        break;

                    case 3:
                        System.out.print("Enter Product ID to remove: ");
                        int removeId = sc.nextInt();

                        cart.removeProduct(removeId);
                        break;

                    case 4:
                        cart.displayCart();

                        System.out.println(
                                "Subtotal: Rs. " + cart.getSubtotal()
                        );

                        if (couponRequested) {
                            System.out.println("Coupon requested: 5%");
                        }
                        break;

                    case 5:
                        if (cart.isEmpty()) {
                            System.out.println("Add products first.");
                        } else if (couponRequested) {
                            System.out.println("Coupon already selected.");
                        } else {
                            couponRequested = true;
                            System.out.println(
                                    "Coupon selected! Extra 5% discount at checkout."
                            );
                        }
                        break;

                    case 6:
                        if (cart.isEmpty()) {
                            System.out.println("Your cart is empty.");
                            break;
                        }

                        // Create bill after cart is finalized
                        Bill bill = new Bill(customer, cart);

                        if (couponRequested) {
                            bill.applyCoupon();
                        }

                        bill.displayBill();

                        System.out.println("\nSelect Payment Method:");
                        System.out.println("1. UPI");
                        System.out.println("2. Credit Card");
                        System.out.println("3. Cash on Delivery");
                        System.out.print("Enter choice: ");

                        int paymentChoice = sc.nextInt();

                        Payment payment;

                        if (paymentChoice == 1) {
                            payment = new UPIPayment(bill.getFinalAmount());
                        } else if (paymentChoice == 2) {
                            payment = new CardPayment(bill.getFinalAmount());
                        } else if (paymentChoice == 3) {
                            payment = new CashPayment(bill.getFinalAmount());
                        } else {
                            System.out.println("Invalid payment method.");
                            break;
                        }

                        payment.displayPaymentDetails();

                        System.out.print(
                                "Confirm payment? (1 = Yes, 0 = No): "
                        );

                        int confirm = sc.nextInt();

                        if (confirm != 1) {
                            System.out.println("Checkout cancelled.");
                            break;
                        }

                        // Save bill first
                        if (!billDAO.saveBill(bill)) {
                            System.out.println("Bill creation failed.");
                            break;
                        }

                        // Record payment and deduct stock
                        if (paymentDAO.savePayment(bill, payment)) {

                            Receipt receipt = new ReceiptPrinter();

                            receipt.generateReceipt(bill, payment);

                            checkoutCompleted = true;

                        } else {
                            System.out.println(
                                    "Payment unsuccessful. Contact the store."
                            );
                        }

                        break;

                    case 7:
                        System.out.println("Bill cancelled.");
                        checkoutCompleted = true;
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }

        sc.close();
    }
}
