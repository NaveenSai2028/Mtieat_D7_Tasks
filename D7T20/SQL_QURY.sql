USE navee_db;

DROP TABLE IF EXISTS marks;
DROP TABLE IF EXISTS students;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department VARCHAR(50),
    age INT
);

CREATE TABLE marks (
    mark_id INT PRIMARY KEY,
    student_id INT,
    subject VARCHAR(50),
    marks INT,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE
);

INSERT INTO students VALUES
(101, 'Naveen', 'AI&DS', 20),
(102, 'Likhith', 'AI&DS', 21),
(103, 'Bindu', 'CSE', 20),
(104, 'Vruthi', 'ECE', 21);

INSERT INTO marks VALUES
(1, 101, 'Java', 92),
(2, 102, 'Java', 85),
(3, 103, 'Java', 78),
(4, 104, 'Java', 92),
(5, 101, 'DBMS', 88);