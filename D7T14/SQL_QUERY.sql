USE navee_db;

DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    phone_number VARCHAR(15),
    city VARCHAR(50)
);

INSERT INTO customers VALUES
(103, 'Bindu', '9876543210', 'Tirupati'),
(101, 'Naveen', '9123456780', 'Palamaner'),
(102, 'Likhith', '9988776655', 'Chittoor');