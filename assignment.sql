CREATE DATABASE IF NOT EXISTS queue_system;
USE queue_system;
DROP TABLE IF EXISTS queue;
CREATE TABLE queue (
    token_no INT NOT NULL AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    service_type VARCHAR(50) NOT NULL,
    status VARCHAR(20) NOT NULL,
    PRIMARY KEY (token_no)
);
DESC queue;
INSERT INTO queue (customer_name, service_type, status)
VALUES ('TestUser', 'TestService', 'WAITING');
SELECT * FROM queue;
