USE navee_db;

DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS departments;

CREATE TABLE departments (
    departmentId INT PRIMARY KEY,
    departmentName VARCHAR(100)
);

CREATE TABLE employees (
    employeeId INT PRIMARY KEY,
    employeeName VARCHAR(100),
    role VARCHAR(50),
    salary DOUBLE,
    departmentId INT,
    FOREIGN KEY (departmentId) REFERENCES departments(departmentId)
);