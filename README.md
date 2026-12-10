# FinCore — Customer & Loan Management System

FinCore is a full-stack customer and loan application management project built with Angular, Java, Spring Boot, Spring Data JPA and MySQL.

## Workflow
1. Create and view customer records in Angular.
2. Create and view loan applications in Angular.
3. Loan Service validates the supplied customer ID by calling Customer Service before saving a loan.
4. Customer and loan records are persisted in separate service-owned MySQL databases.

**Scope boundary:** This is a loan application management demo. It does not implement credit underwriting, approval, disbursement, repayment, authentication or an API Gateway.

## Stack
Java 21, Spring Boot, Spring Web, Spring Data JPA, Maven Wrapper, Angular, TypeScript, HTML/CSS, Angular Router, HttpClient and MySQL.

## Local URLs
| Component | URL |
|---|---|
| Angular | http://localhost:4200 |
| Customer Service | http://localhost:8081/api/customers |
| Loan Service | http://localhost:8082/api/loans |

## Databases
- Customer Service: `fincore_customer`
- Loan Service: `loan_db`

Configure local DB credentials in each service's application configuration. Never commit real passwords.

## Run on Windows
Terminal 1:
```powershell
cd backend/customer-service
.\mvnw.cmd spring-boot:run
```
Terminal 2:
```powershell
cd backend/loan-service
.\mvnw.cmd spring-boot:run
```
Terminal 3:
```powershell
cd frontend/angular-app
npm install
ng serve
```
Open http://localhost:4200.

## APIs
Customer Service:
- POST `/api/customers`
- GET `/api/customers`
- GET `/api/customers/{id}`
- PUT `/api/customers/{id}`
- DELETE `/api/customers/{id}`

Loan Service:
- POST `/api/loans`
- GET `/api/loans`
- GET `/api/loans/{id}`
- PUT `/api/loans/{id}`
- DELETE `/api/loans/{id}`

Confirm exact LoanController mappings and request fields in source before relying on optional routes.

## Known limitations
- Angular customer and loan create/list flows are implemented; update/delete UI and search/filter should be treated as incomplete unless verified.
- Loan form uses a numeric customer ID, not a customer selector.
- No API Gateway, service discovery, authentication, underwriting or repayment lifecycle.
- Automated test coverage needs verification.

See `docs/` for architecture, database, API, execution and test documentation. See `postman/` for an API collection.
