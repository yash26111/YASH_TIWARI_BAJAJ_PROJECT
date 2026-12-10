# Project Overview

## Problem
FinCore provides a simple system for maintaining customer profiles and recording loan applications linked to existing customers.

## Objectives
- Demonstrate two Spring Boot business microservices.
- Demonstrate REST communication between services.
- Integrate Angular with REST APIs.
- Persist data in MySQL.
- Demonstrate an end-to-end customer-to-loan workflow.

## Included
Customer creation/listing, loan creation/listing, customer existence validation during loan creation, separate databases, basic frontend validation and user feedback.

## Excluded
Authentication, authorization, credit scoring, underwriting, loan approval, disbursement, EMI collection, repayment tracking, API Gateway and service discovery.

## Actors
The operator enters and views customer and loan records. Customer Service owns customer data. Loan Service owns loan applications and checks customer references through Customer Service.

## Assumptions
MySQL, a compatible JDK, Node.js/npm and Angular CLI are installed locally.
