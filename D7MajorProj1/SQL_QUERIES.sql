CREATE DATABASE retail_store;
USE retail_store;

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    price DOUBLE NOT NULL CHECK (price > 0),
    stock_quantity INT NOT NULL CHECK (stock_quantity >= 0),
    supplier VARCHAR(100) NOT NULL
);

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    email VARCHAR(100) NOT NULL,
    city VARCHAR(50) NOT NULL
);

CREATE TABLE sales (
    sale_id INT PRIMARY KEY,
    customer_id INT NOT NULL,
    sale_date DATE NOT NULL,
    total_amount DOUBLE NOT NULL CHECK (total_amount >= 0),
    payment_mode VARCHAR(30) NOT NULL DEFAULT 'Cash',
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE sale_items (
    sale_item_id INT AUTO_INCREMENT PRIMARY KEY,
    sale_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL CHECK (quantity > 0),
    price DOUBLE NOT NULL CHECK (price > 0),
    subtotal DOUBLE NOT NULL CHECK (subtotal >= 0),
    FOREIGN KEY (sale_id) REFERENCES sales(sale_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE stock_history (
    history_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    change_type VARCHAR(30) NOT NULL,
    quantity INT NOT NULL,
    change_date DATE NOT NULL,
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

INSERT INTO products VALUES
(101, 'Laptop Pro 15', 'Electronics', 65000.0, 15, 'TechDistributors'),
(102, 'Wireless Mouse', 'Electronics', 850.0, 40, 'TechDistributors'),
(103, 'Mechanical Keyboard', 'Electronics', 3200.0, 8, 'GadgetWorld'),
(104, 'USB-C Hub', 'Electronics', 1500.0, 25, 'GadgetWorld'),
(105, 'Bluetooth Earbuds', 'Electronics', 2400.0, 6, 'AudioMax'),
(106, 'Basmati Rice 5kg', 'Groceries', 650.0, 50, 'AgroFresh'),
(107, 'Olive Oil 1L', 'Groceries', 900.0, 30, 'AgroFresh'),
(108, 'Organic Honey 500g', 'Groceries', 350.0, 9, 'NatureHarvest'),
(109, 'Almonds 1kg', 'Groceries', 800.0, 22, 'NatureHarvest'),
(110, 'Green Tea Box', 'Groceries', 250.0, 35, 'TeaEstate'),
(111, 'Cotton T-Shirt', 'Clothing', 599.0, 45, 'FashionHub'),
(112, 'Denim Jeans', 'Clothing', 1499.0, 20, 'FashionHub'),
(113, 'Running Shoes', 'Footwear', 2999.0, 7, 'SportyStep'),
(114, 'Formal Shirt', 'Clothing', 1199.0, 18, 'StyleCraft'),
(115, 'Winter Jacket', 'Clothing', 3499.0, 12, 'StyleCraft'),
(116, 'Non-Stick Frying Pan', 'Household', 1100.0, 19, 'HomeEssentials'),
(117, 'LED Table Lamp', 'Household', 750.0, 5, 'BrightLite'),
(118, 'Electric Kettle', 'Household', 1350.0, 14, 'HomeEssentials'),
(119, 'Water Bottle 1L', 'Household', 299.0, 60, 'HydroPlus'),
(120, 'Laundry Detergent 2kg', 'Household', 420.0, 28, 'CleanHome');

INSERT INTO customers VALUES
(1, 'Naveen Sai', '9876543210', 'naveen@gmail.com', 'Palamaner'),
(2, 'Likhith H', '9876543211', 'likhith@gmail.com', 'Chittoor'),
(3, 'Bindu A', '9876543212', 'bindu@gmail.com', 'Tirupati'),
(4, 'Vruthi K', '9876543213', 'vruthi@gmail.com', 'Anantapur'),
(5, 'Manojj R', '9876543214', 'manojj@gmail.com', 'Palamaner'),
(6, 'Saniya M', '9876543215', 'saniya@gmail.com', 'Tirupati'),
(7, 'Harish P', '9876543216', 'harish@gmail.com', 'Chittoor'),
(8, 'Karthik S', '9876543217', 'karthik@gmail.com', 'Bengaluru'),
(9, 'Divya T', '9876543218', 'divya@gmail.com', 'Chennai'),
(10, 'Ramesh V', '9876543219', 'ramesh@gmail.com', 'Anantapur');

INSERT INTO sales VALUES
(1001, 1, '2026-11-01', 65850.0, 'Card'),
(1002, 2, '2026-11-02', 3200.0, 'UPI'),
(1003, 3, '2026-11-03', 1550.0, 'Cash'),
(1004, 4, '2026-11-04', 2400.0, 'UPI'),
(1005, 5, '2026-11-05', 1450.0, 'Cash'),
(1006, 6, '2026-11-06', 2098.0, 'Card'),
(1007, 7, '2026-11-07', 2999.0, 'UPI'),
(1008, 8, '2026-11-08', 4698.0, 'Card'),
(1009, 9, '2026-11-09', 1850.0, 'Cash'),
(1010, 10, '2026-11-10', 719.0, 'UPI'),
(1011, 1, '2026-11-11', 1500.0, 'UPI'),
(1012, 2, '2026-11-12', 1300.0, 'Cash'),
(1013, 3, '2026-11-13', 900.0, 'Card'),
(1014, 4, '2026-11-14', 800.0, 'UPI'),
(1015, 5, '2026-11-15', 500.0, 'Cash'),
(1016, 6, '2026-11-16', 1198.0, 'UPI'),
(1017, 7, '2026-11-17', 1499.0, 'Card'),
(1018, 8, '2026-11-18', 1199.0, 'Cash'),
(1019, 9, '2026-11-19', 3499.0, 'Card'),
(1020, 10, '2026-11-20', 1100.0, 'UPI'),
(1021, 1, '2026-11-21', 750.0, 'Cash'),
(1022, 2, '2026-11-22', 1350.0, 'UPI'),
(1023, 3, '2026-11-23', 598.0, 'Cash'),
(1024, 4, '2026-11-24', 840.0, 'UPI'),
(1025, 5, '2026-11-25', 1700.0, 'Card'),
(1026, 6, '2026-11-26', 6400.0, 'Card'),
(1027, 7, '2026-11-27', 3000.0, 'UPI'),
(1028, 8, '2026-11-28', 4800.0, 'Card'),
(1029, 9, '2026-11-29', 1950.0, 'Cash'),
(1030, 10, '2026-11-30', 2700.0, 'UPI');

INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES
(1001, 101, 1, 65000.0, 65000.0),
(1001, 102, 1, 850.0, 850.0),
(1002, 103, 1, 3200.0, 3200.0),
(1003, 106, 1, 650.0, 650.0),
(1003, 107, 1, 900.0, 900.0),
(1004, 105, 1, 2400.0, 2400.0),
(1005, 108, 1, 350.0, 350.0),
(1005, 116, 1, 1100.0, 1100.0),
(1006, 111, 1, 599.0, 599.0),
(1006, 112, 1, 1499.0, 1499.0),
(1007, 113, 1, 2999.0, 2999.0),
(1008, 114, 1, 1199.0, 1199.0),
(1008, 115, 1, 3499.0, 3499.0),
(1009, 117, 1, 750.0, 750.0),
(1009, 116, 1, 1100.0, 1100.0),
(1010, 119, 1, 299.0, 299.0),
(1010, 120, 1, 420.0, 420.0),
(1011, 104, 1, 1500.0, 1500.0),
(1012, 106, 2, 650.0, 1300.0),
(1013, 107, 1, 900.0, 900.0),
(1014, 109, 1, 800.0, 800.0),
(1015, 110, 2, 250.0, 500.0),
(1016, 111, 2, 599.0, 1198.0),
(1017, 112, 1, 1499.0, 1499.0),
(1018, 114, 1, 1199.0, 1199.0),
(1019, 115, 1, 3499.0, 3499.0),
(1020, 116, 1, 1100.0, 1100.0),
(1021, 117, 1, 750.0, 750.0),
(1022, 118, 1, 1350.0, 1350.0),
(1023, 119, 2, 299.0, 598.0),
(1024, 120, 2, 420.0, 840.0),
(1025, 102, 2, 850.0, 1700.0),
(1026, 103, 2, 3200.0, 6400.0),
(1027, 104, 2, 1500.0, 3000.0),
(1028, 105, 2, 2400.0, 4800.0),
(1029, 106, 3, 650.0, 1950.0),
(1030, 107, 3, 900.0, 900.0);

INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES
(101, 'STOCK_IN', 16, '2026-10-25'),
(101, 'SALE', 1, '2026-11-01'),
(102, 'STOCK_IN', 43, '2026-10-25'),
(102, 'SALE', 3, '2026-11-25'),
(103, 'STOCK_IN', 11, '2026-10-25'),
(103, 'SALE', 3, '2026-11-26');