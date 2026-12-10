-- Fictional data only. Run only after verifying schema.sql matches the JPA mappings.
USE fincore_customer;
INSERT INTO customer (full_name,email,phone,monthly_income,employment_type) VALUES
('Demo Customer One','demo1@example.test','9000000001',55000.00,'SALARIED'),
('Demo Customer Two','demo2@example.test','9000000002',72000.00,'BUSINESS');

USE loan_db;
-- Customer ID 1 must exist in Customer Service DB.
INSERT INTO loan (customer_id,loan_amount,interest_rate,tenure_months,loan_type,loan_status,application_date)
VALUES (1,150000.00,10.500,24,'PERSONAL','PENDING',CURRENT_DATE);
