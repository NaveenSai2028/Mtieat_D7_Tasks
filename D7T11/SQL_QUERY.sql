USE navee_db;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department VARCHAR(50),
    age INT,
    marks DOUBLE
);

INSERT INTO students VALUES
(101, 'Naveen', 'AI&DS', 20, 88.5),
(102, 'Likhith', 'AI&DS', 21, 84.0),
(103, 'Bindu', 'CSE', 20, 91.2);