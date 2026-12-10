# Test Cases

Record actual results and keep screenshots in `docs/screenshots/`. Do not mark unexecuted cases as passed.

| ID | Scenario | Expected result | Current evidence/status |
|---|---|---|---|
| TC-01 | Load customer list | Customers display | Observed working |
| TC-02 | Create customer | Customer saved and listed | Observed working |
| TC-03 | Create loan for existing customer | Loan saved and listed | Observed working |
| TC-04 | Refresh after creation | Records remain visible | Verify once before submission |
| TC-05 | Loan with unknown customer ID | Request rejected; no loan saved | Negative integration case previously tested; capture evidence if possible |
| TC-06 | Submit invalid customer form | Validation feedback; no invalid record | Verify |
| TC-07 | Duplicate customer email | Duplicate rejected | Verify |
| TC-08 | Customer Service unavailable during loan creation | Dependency failure returned | Verify if time permits |
| TC-09 | Update/delete API | Record updated/deleted | Verify routes and outcomes |

For each test, record input, steps, expected result, actual result, pass/fail and screenshot reference.
