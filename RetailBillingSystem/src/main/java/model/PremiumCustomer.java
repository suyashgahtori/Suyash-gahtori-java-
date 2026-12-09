
package model;

public class PremiumCustomer extends Customer {

    public PremiumCustomer(int customerId, String name) {
        super(customerId, name);
    }

    @Override
    public double getDiscountRate() {
        return 0.15;
    }

    @Override
    public String getCustomerType() {
        return "Premium";
    }
}
