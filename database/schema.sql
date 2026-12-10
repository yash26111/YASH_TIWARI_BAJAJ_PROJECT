-- Starter DDL: verify table and column names against JPA entities before execution.
CREATE DATABASE IF NOT EXISTS fincore_customer;
CREATE DATABASE IF NOT EXISTS loan_db;

USE fincore_customer;
CREATE TABLE IF NOT EXISTS customer (
 id BIGINT NOT NULL AUTO_INCREMENT,
 full_name VARCHAR(255) NOT NULL,
 email VARCHAR(255) NOT NULL,
 phone VARCHAR(32),
 monthly_income DECIMAL(15,2),
 employment_type VARCHAR(64),
 PRIMARY KEY (id),
 UNIQUE KEY uk_customer_email (email)
);

USE loan_db;
CREATE TABLE IF NOT EXISTS loan (
 id BIGINT NOT NULL AUTO_INCREMENT,
 customer_id BIGINT NOT NULL,
 loan_amount DECIMAL(15,2) NOT NULL,
 interest_rate DECIMAL(7,3) NOT NULL,
 tenure_months INT NOT NULL,
 loan_type VARCHAR(64),
 loan_status VARCHAR(32),
 application_date DATE,
 PRIMARY KEY (id),
 KEY idx_loan_customer_id (customer_id)
);
-- No cross-database FK; customer_id is validated by REST.
