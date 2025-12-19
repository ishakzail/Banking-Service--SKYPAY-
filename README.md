# Banking Service

A simple Java-based banking service (for SKAYPAY TEST) that simulates basic account operations including deposits, withdrawals, and statement printing.

## 📋 Overview

This project implements a banking account system following object-oriented design principles. It provides core banking functionalities with proper validation and exception handling.

## 🏗️ Project Structure

```
Skaypay-bankingService/
└── src/
    ├── Main.java                              # Entry point & test cases
    ├── Entites/
    │   ├── Transaction.java                   # Transaction data model
    │   └── StatementPrinter.java              # Statement formatting & printing
    ├── Enums/
    │   └── TransactionType.java               # Transaction type enumeration
    ├── Exceptions/
    │   └── InsufficientFundsException.java    # Custom exception for insufficient funds
    ├── Interfaces/
    │   └── AccountService.java                # Account service interface
    └── Services/
        └── AccountServiceImpl.java            # Account service implementation
```

## 🔄 Application Flow

```mermaid
flowchart TD
    A[Create Account] --> B{Initial Balance?}
    B -->|Default 0| C[Initialize with balance = 0]
    B -->|Custom value| D[Initialize with custom balance]
    C --> E[Record INITIAL transaction]
    D --> E
    E --> F[Account Ready]
    
    F --> G{Operation}
    G -->|Deposit| H[Validate amount > 0]
    G -->|Withdraw| I[Validate amount > 0]
    G -->|Print Statement| N[StatementPrinter.print]
    
    H -->|Valid| J[Add to balance]
    H -->|Invalid| K[Throw IllegalArgumentException]
    
    I -->|Valid| L[Check sufficient funds]
    L -->|Sufficient| M[Subtract from balance]
    L -->|Insufficient| O[Throw InsufficientFundsException]
    I -->|Invalid| K
    
    J --> P[Record DEPOSIT transaction]
    M --> Q[Record WITHDRAWAL transaction]
    
    N --> R[Display formatted statement]
```

## 📐 Design Principles

- **Interface Segregation**: `AccountService` interface defines only essential operations
- **Single Responsibility**: Each class has a single, well-defined purpose
- **Encapsulation**: Transaction details are managed internally with controlled access
- **Exception Handling**: Custom exceptions provide meaningful error messages
- **Immutable Transactions**: Once created, transactions cannot be modified

## 📦 Components

### 1. AccountService Interface
Defines the contract for account operations:
- `deposit(int amount)` - Add funds to the account
- `withdraw(int amount)` - Remove funds from the account
- `printStatement()` - Display transaction history

### 2. AccountServiceImpl
The main implementation of the banking service:
- Maintains a list of all transactions
- Tracks current balance
- Validates all operations before execution
- Supports both zero and custom initial balances (including negative for credit scenarios)

### 3. Transaction
Data model representing a single transaction:
- **date**: Transaction date (formatted as `dd-MM-yyyy`)
- **amount**: Transaction amount
- **type**: Type of transaction (INITIAL, DEPOSIT, WITHDRAWAL)
- **balance**: Account balance after the transaction

### 4. TransactionType
Enum defining transaction categories:
- `INITIAL` - Account opening balance
- `DEPOSIT` - Money added to account
- `WITHDRAWAL` - Money removed from account

### 5. StatementPrinter
Handles the formatting and printing of account statements:
- Prints header row: `DATE | AMOUNT | BALANCE`
- Formats amounts with `+` for deposits and `-` for withdrawals

### 6. InsufficientFundsException
Custom runtime exception thrown when:
- A withdrawal amount exceeds the available balance
- Provides detailed error message with requested and available amounts

## ✅ Validation Rules

| Rule | Exception Thrown |
|------|------------------|
| Deposit/Withdrawal amount must be > 0 | `IllegalArgumentException` |
| Withdrawal amount must not exceed balance | `InsufficientFundsException` |

## 🧪 Test Cases

The `Main.java` file includes 5 comprehensive test scenarios:

| Test | Description | Expected Outcome |
|------|-------------|------------------|
| **Test 1** | Normal operations (deposit, withdraw) | Successful transactions, correct balance |
| **Test 2** | Starting with negative balance (credit) | Account accepts negative initial balance |
| **Test 3** | Withdrawal exceeding balance | `InsufficientFundsException` thrown |
| **Test 4** | Invalid amount (zero/negative) | `IllegalArgumentException` thrown |
| **Test 5** | Withdrawal from negative balance | `InsufficientFundsException` thrown |

## 💻 Sample Output

```
=== Test 1: Normal operations ===
DATE       |  AMOUNT  |  BALANCE
19-12-2024 |   0      |  0
19-12-2024 |   +1000  |  1000
19-12-2024 |   +500   |  1500
19-12-2024 |   -300   |  1200

Current balance: 1200
```

## 🚀 How to Run

1. **Compile the project:**
   ```bash
   cd Skaypay-bankingService/src
   javac Main.java Services/*.java Entites/*.java Enums/*.java Exceptions/*.java Interfaces/*.java
   ```

2. **Run the application:**
   ```bash
   java Main
   ```

## 🔧 Usage Example

```java
// Create a new account with default balance (0)
AccountServiceImpl account = new AccountServiceImpl();

// Or create an account with initial balance
AccountServiceImpl accountWithCredit = new AccountServiceImpl(-500);

// Deposit money
account.deposit(1000);

// Withdraw money
account.withdraw(300);

// Print statement
account.printStatement();

// Get current balance
int balance = account.getBalance();
```
