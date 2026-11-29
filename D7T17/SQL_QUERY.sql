USE navee_db;

DROP TABLE IF EXISTS customer;

CREATE TABLE customer (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    email VARCHAR(100),
    phone_number VARCHAR(15)
);

INSERT INTO customer VALUES
(1, 'Naveen Sai', 'naveen@example.com', '9876543210'),
(2, 'Likhith H', 'likhith@example.com', '9876543211'),
(3, 'Bindu A', 'bindu@example.com', '9876543212'),
(4, 'Vruthi K', 'vruthi@example.com', '9876543213'),
(5, 'Manojj R', 'manojj@example.com', '9876543214'),
(6, 'Saniya M', 'saniya@example.com', '9876543215'),
(7, 'Harish P', 'harish@example.com', '9876543216'),
(8, 'Karthik S', 'karthik@example.com', '9876543217'),
(9, 'Divya T', 'divya@example.com', '9876543218'),
(10, 'Ramesh V', 'ramesh@example.com', '9876543219');