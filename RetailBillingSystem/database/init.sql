
USE retail_billing;

CREATE TABLE customers (
                           customer_id INT PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           category VARCHAR(20) NOT NULL
);

CREATE TABLE products (
                          product_id INT PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          price DECIMAL(10,2) NOT NULL,
                          stock INT NOT NULL
);

CREATE TABLE bills (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    subtotal DECIMAL(10,2) DEFAULT 0,
    discount_amount DECIMAL(10,2) DEFAULT 0,
    coupon_used BOOLEAN DEFAULT FALSE,
    final_amount DECIMAL(10,2) DEFAULT 0,
    status VARCHAR(20) DEFAULT 'DRAFT',
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
) AUTO_INCREMENT = 1001;

CREATE TABLE bill_items (
                            item_id INT AUTO_INCREMENT PRIMARY KEY,
                            bill_id INT NOT NULL,
                            product_id INT NOT NULL,
                            quantity INT NOT NULL,
                            unit_price DECIMAL(10,2) NOT NULL,
                            FOREIGN KEY (bill_id) REFERENCES bills(bill_id),
                            FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE payments (
                          payment_id INT AUTO_INCREMENT PRIMARY KEY,
                          bill_id INT NOT NULL,
                          payment_type VARCHAR(30) NOT NULL,
                          amount DECIMAL(10,2) NOT NULL,
                          fee DECIMAL(10,2) NOT NULL,
                          payment_status VARCHAR(30),
                          FOREIGN KEY (bill_id) REFERENCES bills(bill_id)
);

INSERT INTO products VALUES
                         (101, 'Keyboard', 1200.00, 10),
                         (102, 'Mouse', 600.00, 10),
                         (103, 'Headphones', 2000.00, 10);
