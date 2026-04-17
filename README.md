# Drools Claim Service

Spring Boot microservice that integrates the Drools rule engine to process insurance claims.

## Features
- REST API for claim processing
- Drools DRL rules for:
  - high-value claim flagging
  - senior discount
  - auto approval for small claims
  - fraud checks
- Externalized business logic for maintainability

## Tech Stack
- Java
- Spring Boot
- Drools
- Maven

## Endpoint

POST /claims/process

## Sample Request

```json
{
  "amount": 15000,
  "type": "AUTO",
  "customerAge": 65
}