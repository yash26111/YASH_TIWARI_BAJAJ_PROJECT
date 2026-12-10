# Architecture

```mermaid
flowchart LR
  U[User / Browser] --> A[Angular SPA :4200]
  A -->|REST /api/customers| C[Customer Service :8081]
  A -->|REST /api/loans| L[Loan Service :8082]
  C -->|JPA| CDB[(MySQL fincore_customer)]
  L -->|JPA| LDB[(MySQL loan_db)]
  L -->|HTTP customer validation| C
```

## Responsibilities
- Angular: forms, lists, routing and HTTP API calls.
- Customer Service: customer operations and customer persistence.
- Loan Service: loan operations, loan persistence and customer-reference validation.
- `fincore_customer`: Customer Service-owned database.
- `loan_db`: Loan Service-owned database.

## Loan creation flow
1. Angular sends POST `/api/loans` to port 8082.
2. Loan Service calls Customer Service at port 8081 to verify `customerId`.
3. If the customer exists, Loan Service saves the loan in its own database.
4. Angular refreshes the loan list.

Backend layering: Controller → Service → Repository → Database.

Loan Service stores a customer ID and validates it over REST; it does not directly query the Customer Service database. API Gateway and service discovery are not implemented.
