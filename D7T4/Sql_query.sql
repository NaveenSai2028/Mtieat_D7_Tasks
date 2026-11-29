USE navee_db;

DROP TABLE IF EXISTS products;

CREATE TABLE products (
    productId INT PRIMARY KEY,
    productName VARCHAR(100),
    category VARCHAR(50),
    price DOUBLE,
    stockQuantity INT
);
