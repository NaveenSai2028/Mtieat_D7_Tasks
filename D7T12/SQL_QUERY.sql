USE navee_db;

DROP TABLE IF EXISTS employees;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);

INSERT INTO employees VALUES
(101, 'Naveen', 'AI&DS', 75000.0),
(102, 'Likhith', 'IT', 68000.0),
(103, 'Bindu', 'AI&DS', 82000.0);