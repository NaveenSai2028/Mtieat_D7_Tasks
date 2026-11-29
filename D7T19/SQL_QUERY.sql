USE navee_db;

DROP TABLE IF EXISTS orders;

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    product_name VARCHAR(100),
    total_amount DOUBLE,
    order_status VARCHAR(30)
);

INSERT INTO orders VALUES
(101, 'Naveen', 'Laptop', 65000.0, 'Pending'),
(102, 'Likhith', 'Smartphone', 25000.0, 'Pending'),
(103, 'Bindu', 'Headphones', 2000.0, 'Delivered'),
(104, 'Vruthi', 'Smartwatch', 4500.0, 'Pending');