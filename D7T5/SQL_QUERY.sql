USE navee_db;

DROP TABLE IF EXISTS books;
DROP TABLE IF EXISTS members;

CREATE TABLE books (
    bookId INT PRIMARY KEY,
    bookName VARCHAR(100),
    author VARCHAR(100),
    availableCopies INT
);

CREATE TABLE members (
    memberId INT PRIMARY KEY,
    memberName VARCHAR(100),
    memberType VARCHAR(30)
);


