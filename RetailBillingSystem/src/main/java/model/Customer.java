
package model;

public abstract class Customer {

    protected int customerId;
    protected String name;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public abstract double getDiscountRate();

    public abstract String getCustomerType();
}
