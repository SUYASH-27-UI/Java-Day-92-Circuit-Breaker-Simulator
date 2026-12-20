# Java-Day-92-Circuit-Breaker-Simulator
# Java Day 92 – Circuit Breaker Pattern Simulator

## Description
A Java project that simulates the Circuit Breaker design pattern used in distributed systems to prevent repeated calls to failing services.

## Features
- Three states: CLOSED, OPEN, HALF_OPEN.
- Tracks consecutive failures.
- Opens the circuit after reaching a failure threshold.
- Blocks requests while OPEN.
- Simulates recovery using a reset timeout.
- Closes the circuit after a successful recovery request.

## Technologies
- Java
- OOP
- State Management
- Design Patterns

## Compile
```bash
javac Main.java
```

## Run
```bash
java Main
```

## Learning Outcomes
Learned how circuit breakers work, how services recover from failures, and how state-based design patterns can improve application reliability.

## Note
This is an educational simulation, not a production-ready distributed circuit breaker.
