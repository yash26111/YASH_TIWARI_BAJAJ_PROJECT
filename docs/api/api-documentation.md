# API Documentation

Base URLs: Customer Service `http://localhost:8081`; Loan Service `http://localhost:8082`.

## Customer Service
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/customers` | Create customer |
| GET | `/api/customers` | List customers |
| GET | `/api/customers/{id}` | Retrieve customer |
| PUT | `/api/customers/{id}` | Update customer |
| DELETE | `/api/customers/{id}` | Delete customer |

Example request:
```json
{"fullName":"Demo Customer","email":"demo@example.test","phone":"9000000000","monthlyIncome":55000,"employmentType":"SALARIED"}
```

## Loan Service
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/loans` | Create loan after customer validation |
| GET | `/api/loans` | List loans |
| GET | `/api/loans/{id}` | Retrieve loan |
| PUT | `/api/loans/{id}` | Update loan; validates customer |
| DELETE | `/api/loans/{id}` | Delete loan |

Example request:
```json
{"customerId":1,"loanAmount":150000,"interestRate":10.5,"tenureMonths":24,"loanType":"PERSONAL","loanStatus":"PENDING","applicationDate":"2026-12-10"}
```

Loan creation validates `customerId` through Customer Service. A missing customer should be rejected; Customer Service unavailability should produce a dependency error. Confirm exact controller mappings, status codes and DTO/entity fields in source before treating this as a final API contract.
