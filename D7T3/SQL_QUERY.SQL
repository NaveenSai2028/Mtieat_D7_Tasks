USE navee_db;

CREATE TABLE bank_accounts (
    accountId INT PRIMARY KEY,
    customerName VARCHAR(100),
    accountType VARCHAR(30),
    balance DOUBLE
);