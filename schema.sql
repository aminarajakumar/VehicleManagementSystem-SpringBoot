-- Optional: Hibernate (ddl-auto=update) creates this automatically.
CREATE DATABASE IF NOT EXISTS vehicle_db;
USE vehicle_db;

CREATE TABLE IF NOT EXISTS vehicle (
    id         INT          PRIMARY KEY AUTO_INCREMENT,
    model      VARCHAR(100) NOT NULL,
    brand      VARCHAR(50)  NOT NULL,
    year       INT          NOT NULL,
    ownername  VARCHAR(100) NOT NULL
);
