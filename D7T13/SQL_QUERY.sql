USE navee_db;

DROP TABLE IF EXISTS products;

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DOUBLE
);

INSERT INTO products VALUES
(1, 'Laptop', 'Electronics', 65000.0),
(2, 'Smartphone', 'Electronics', 25000.0),
(3, 'Running Shoes', 'Footwear', 3500.0),
(4, 'T-Shirt', 'Apparel', 800.0),
(5, 'Headphones', 'Electronics', 2000.0);