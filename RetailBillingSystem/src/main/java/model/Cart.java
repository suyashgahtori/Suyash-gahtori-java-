
package model;

public class Cart {

    private Product[] products;
    private int[] quantities;
    private int itemCount;

    public Cart() {
        products = new Product[50];
        quantities = new int[50];
        itemCount = 0;
    }

    // Add product to cart
    public boolean addProduct(Product product, int quantity) {

        if (quantity <= 0 || quantity > product.getStock()) {
            System.out.println("Invalid quantity or insufficient stock.");
            return false;
        }

        // Check whether product already exists
        for (int i = 0; i < itemCount; i++) {

            if (products[i].getProductId() == product.getProductId()) {

                if (quantities[i] + quantity > product.getStock()) {
                    System.out.println("Not enough stock available.");
                    return false;
                }

                quantities[i] += quantity;
                System.out.println("Quantity updated successfully.");
                return true;
            }
        }

        if (itemCount == products.length) {
            System.out.println("Cart is full.");
            return false;
        }

        products[itemCount] = product;
        quantities[itemCount] = quantity;
        itemCount++;

        System.out.println("Product added successfully.");
        return true;
    }

    // Remove a product completely from cart
    public boolean removeProduct(int productId) {

        for (int i = 0; i < itemCount; i++) {

            if (products[i].getProductId() == productId) {

                for (int j = i; j < itemCount - 1; j++) {
                    products[j] = products[j + 1];
                    quantities[j] = quantities[j + 1];
                }

                itemCount--;
                products[itemCount] = null;
                quantities[itemCount] = 0;

                System.out.println("Product removed successfully.");
                return true;
            }
        }

        System.out.println("Product not found in cart.");
        return false;
    }

    // Display cart
    public void displayCart() {

        if (itemCount == 0) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n------ YOUR CART ------");

        for (int i = 0; i < itemCount; i++) {

            double amount = products[i].getPrice() * quantities[i];

            System.out.println(
                    products[i].getName()
                            + " | Quantity: " + quantities[i]
                            + " | Amount: Rs. " + amount
            );
        }

        System.out.println("Subtotal: Rs. " + getSubtotal());
    }

    // Calculate subtotal
    public double getSubtotal() {

        double subtotal = 0;

        for (int i = 0; i < itemCount; i++) {
            subtotal += products[i].getPrice() * quantities[i];
        }

        return subtotal;
    }

    public boolean isEmpty() {
        return itemCount == 0;
    }

    public int getItemCount() {
        return itemCount;
    }

    public Product getProduct(int index) {
        return products[index];
    }

    public int getQuantity(int index) {
        return quantities[index];
    }
}
