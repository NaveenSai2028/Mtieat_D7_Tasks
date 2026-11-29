USE navee_db;

DROP TABLE IF EXISTS books;

CREATE TABLE books (
    book_id INT PRIMARY KEY,
    book_name VARCHAR(100),
    author VARCHAR(100),
    category VARCHAR(50),
    available_copies INT
);

INSERT INTO books VALUES
(1, 'Effective Java', 'Joshua Bloch', 'Programming', 5),
(2, 'Clean Code', 'Robert C. Martin', 'Programming', 4),
(3, 'Java Concurrency in Practice', 'Joshua Bloch', 'Programming', 3),
(4, 'Design Patterns', 'Erich Gamma', 'Software Engineering', 2),
(5, 'The Pragmatic Programmer', 'Andrew Hunt', 'Software Engineering', 6);