USE navee_db;

DROP TABLE IF EXISTS vehicles;

CREATE TABLE vehicles (
    vehicleId INT PRIMARY KEY,
    vehicleName VARCHAR(100),
    vehicleType VARCHAR(50),
    rentPerDay DOUBLE,
    availability VARCHAR(20)
);