
package model;

public class RegularCustomer extends Customer {

    public RegularCustomer(int customerId, String name) {
        super(customerId, name);
    }

    @Override
    public double getDiscountRate() {
        return 0.05;
    }

    @Override
    public String getCustomerType() {
        return "Regular";
    }
}
