# Console Banking System (Week 1)

A simple in-memory Java console application that creates bank accounts (`SAVINGS` or `CURRENT`), processes deposits and withdrawals, and tracks transaction history.

## Features
- **Account Creation:** Generates unique 6-digit account numbers (`100000`–`999999`) for `SAVINGS` or `CURRENT` accounts.
- **Deposits & Withdrawals:** Rejects negative/zero amounts and overdrafts without crashing.
- **Savings Account Rules:** Enforces a `500.00` minimum deposit and a `500.00` minimum balance requirement for `SAVINGS` accounts.
- **Transaction History:** Records account creation, deposits, and withdrawals for every account.

## Prerequisites
- Java 17 or higher (built and tested with JDK 25)
- Maven (or run directly with `javac` / `java`)

## How to Compile and Run

### Option 1: Using `javac` and `java`
From the project root folder (`Week1`):

```bash
mkdir -p out
javac -d out src/main/java/com/example/demo/*.java
java -cp out com.example.demo.Main