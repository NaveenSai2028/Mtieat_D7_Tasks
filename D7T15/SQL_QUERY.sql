USE navee_db;

DROP TABLE IF EXISTS attendance;

CREATE TABLE attendance (
    attendance_id INT PRIMARY KEY,
    student_id INT,
    student_name VARCHAR(100),
    total_classes INT,
    attended_classes INT,
    attendance_percentage DOUBLE
);