USE navee_db;

DROP TABLE IF EXISTS exam_results;

CREATE TABLE exam_results (
    resultId INT PRIMARY KEY,
    studentId INT,
    studentName VARCHAR(100),
    subject VARCHAR(50),
    marks INT,
    result VARCHAR(20)
);