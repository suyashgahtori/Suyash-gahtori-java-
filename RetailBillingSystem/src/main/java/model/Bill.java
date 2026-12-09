
package model;

public class Bill {

    private static int nextBillId = 1001;

    private int billId;
    private Customer customer;
    private Cart cart;

    private double subtotal;
    private double customerDiscount;
    private double couponDiscount;

    private boolean couponApplied;

    public Bill(Customer customer, Cart cart) {
        this.billId = nextBillId++;
        this.customer = customer;
        this.cart = cart;
        this.subtotal = cart.getSubtotal();
        this.customerDiscount = 0;
        this.couponDiscount = 0;
        this.couponApplied = false;
    }

    // Apply regular or premium customer discount
    public void calculateCustomerDiscount() {

        customerDiscount = subtotal * customer.getDiscountRate();
    }

    // Apply additional 5% promotional coupon
    public boolean applyCoupon() {

        if (couponApplied) {
            System.out.println("Coupon has already been applied.");
            return false;
        }

        if (cart.isEmpty()) {
            System.out.println("Cannot apply coupon to an empty cart.");
            return false;
        }

        calculateCustomerDiscount();

        double amountAfterDiscount = subtotal - customerDiscount;

        couponDiscount = amountAfterDiscount * 0.05;

        couponApplied = true;

        System.out.println("Promotional coupon applied successfully!");
        return true;
    }

    // Calculate final amount
    public double getFinalAmount() {

        calculateCustomerDiscount();

        return subtotal - customerDiscount - couponDiscount;
    }

    // Display bill
    public void displayBill() {

        calculateCustomerDiscount();

        System.out.println("\n========== BILL ==========");
        System.out.println("Bill ID: " + billId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Customer Type: " + customer.getCustomerType());

        cart.displayCart();

        System.out.println("Subtotal: Rs. " + subtotal);
        System.out.println("Customer Discount: Rs. " + customerDiscount);
        System.out.println("Coupon Discount: Rs. " + couponDiscount);
        System.out.println("Final Amount: Rs. " + getFinalAmount());

        System.out.println("==========================");
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
        if (nextBillId <= billId) {
            nextBillId = billId + 1;
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public Cart getCart() {
        return cart;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getCustomerDiscount() {
        return customerDiscount;
    }

    public double getCouponDiscount() {
        return couponDiscount;
    }

    public boolean isCouponApplied() {
        return couponApplied;
    }
}
