# Execution Guide — Windows

## Prerequisites
JDK compatible with the project (developed using Java 21), MySQL Server, Node.js/npm, Angular CLI and Git.

## Configure
Start MySQL. Ensure `fincore_customer` and `loan_db` exist. Check each service's local application configuration for JDBC URL, username, password and port. Keep credentials out of Git. Loan Service should call Customer Service at `http://localhost:8081`.

## Start services
Customer Service, Terminal 1:
```powershell
cd backend/customer-service
.\mvnw.cmd spring-boot:run
```
Loan Service, Terminal 2:
```powershell
cd backend/loan-service
.\mvnw.cmd spring-boot:run
```
Angular, Terminal 3:
```powershell
cd frontend/angular-app
npm install
ng serve
```

Open `http://localhost:4200`. Verify APIs at `http://localhost:8081/api/customers` and `http://localhost:8082/api/loans`.

## Stop
Press Ctrl+C in each terminal. If a port is already occupied, check whether the service is already running before starting another instance.

## Troubleshooting
- MySQL connection error: check MySQL status, database names and local credentials.
- Loan creation failure: check Customer Service is running and the customer ID exists.
- Angular API error: check both services and CORS for `http://localhost:4200`.
