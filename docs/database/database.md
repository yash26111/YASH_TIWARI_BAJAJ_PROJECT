# Database Design

Customer Service owns `fincore_customer`; Loan Service owns `loan_db`. The loan table stores `customer_id`, which is validated by calling Customer Service. There is no cross-service foreign key.

## Customer fields
`id`, `full_name`, `email`, `phone`, `monthly_income`, `employment_type`.

## Loan fields
`id`, `customer_id`, `loan_amount`, `interest_rate`, `tenure_months`, `loan_type`, `loan_status`, `application_date`.

**Important:** The accompanying DDL is a starter example inferred from the documented Java entity fields. Verify `@Table`, `@Column`, ID generation, precision/scale and Hibernate naming strategy against the actual entity classes before running it. Do not run DDL against an existing database without a backup.
