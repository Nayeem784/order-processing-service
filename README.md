# Order Processing Service

## Overview
A Spring Boot REST API demonstrating global exception handling and structured logging.

## Tech Stack
- Java 17
- Spring Boot 3.2.2
- Spring Web
- Logback
- Maven

## Exception Handling
- OrderNotFoundException → 404 NOT FOUND
- InvalidOrderStateException → 400 BAD REQUEST
- Centralized handling using @ControllerAdvice

## Logging
- INFO: order created
- WARN: validation failure
- ERROR: unexpected exceptions
- Controllers do not log

## Logback
- Console logging
- Rolling file logging
- Daily rotation, 7-day retention

## Async Logging
Async logging writes logs in a separate thread.
- Advantage: better performance
- Risk: possible log loss on crash

## Run
mvn spring-boot:run
