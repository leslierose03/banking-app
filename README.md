# 💻 Java Exercise: Simple Banking Application with Exceptions

## 🧑‍🎓 Level: Beginner
### 🧠 Concepts Covered:
- Interfaces
- Abstract classes
- Inheritance
- Encapsulation
- Exceptions (try-catch, custom exceptions)

---

## 📝 Objective

Design and implement a simple banking application using object-oriented programming principles in Java. The focus is on using **interfaces**, **abstract classes**, **inheritance**, and **exceptions** effectively to handle errors and special cases.

---

## 📘 Background

A bank manages different types of accounts. All accounts share common operations like depositing and withdrawing money. However, each account type can have specific rules for withdrawals and overdrafts.

Additionally, you are requi[bankingapp](src/com/mba/bankingapp)red to handle errors such as:
- Invalid deposit amounts (negative deposits).
- Invalid withdrawal amounts (attempting to withdraw more than the available balance or overdraft limit).
- Minimum balance requirements for specific account types.

You will model this scenario in Java using:
- **Interfaces** to define common account operations.
- **Abstract classes** to provide partial implementation.
- **Concrete classes** for specific account types.
- **Exceptions** to handle error scenarios gracefully.

---
## 🧱 Requirements

### 1. Create an Interface: `AccountOperations`

Define the following methods:

```java
public interface AccountOperations {
    void deposit(double amount) throws InvalidDepositAmountException;
    void withdraw(double amount) throws InsufficientBalanceException, InvalidWithdrawalAmountException;
    void displayBalance();
}
```

### 2. Create Custom Exceptions

Create the following custom exceptions:

1. `InvalidDepositAmountException`: Thrown if the deposit amount is negative.
2. `InsufficientBalanceException`: Thrown if an account does not have enough balance to complete a withdrawal.
3. `InvalidWithdrawalAmountException`: Thrown if a withdrawal amount is invalid (e.g., less than zero).

```java
public class InvalidDepositAmountException extends Exception {
    public InvalidDepositAmountException(String message) {
        super(message);
    }
}

public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class InvalidWithdrawalAmountException extends Exception {
    public InvalidWithdrawalAmountException(String message) {
        super(message);
    }
}
```

---

### 3. Create an Abstract Class: `BankAccount`

This class should:
- Implement `AccountOperations`
- Contain the following fields:

```java
protected String accountNumber;
protected double balance;
```

- Include a constructor to initialize `accountNumber` and an initial balance.
- Provide implementations for:
    - `deposit(double amount)`
    - `displayBalance()`
- Throw an `InvalidDepositAmountException` if the deposit is negative.
- Leave the `withdraw(double amount)` method **abstract**, and handle the exceptions in the concrete classes.

---

### 4. Create Concrete Classes

#### a. `SavingsAccount`
- Extends `BankAccount`
- Allows withdrawal **only if** the balance after withdrawal is **≥ 500**
- If a withdrawal would reduce the balance below 500, throw an `InsufficientBalanceException`.
#### b. `CurrentAccount`
- Extends `BankAccount`
- Allows overdraft up to **-1000**
- If a withdrawal would exceed the overdraft limit, throw an `InsufficientBalanceException`.

---

### 5. Create a `Main` Class to Test

In the `Main` class:
- Create one `SavingsAccount` and one `CurrentAccount`
- Perform:
    - Deposits (including negative deposits to trigger exceptions)
    - Withdrawals (valid and invalid scenarios, including overdraft and insufficient balance)
- Display balance after each operation
- Use `try-catch` blocks to handle exceptions gracefully

---

## 🧪 Sample Output

```text
--- Savings Account ---
Depositing 1000...
Balance: 1000.0

Withdrawing 400...
Balance: 600.0

Withdrawing 200...
Withdrawal denied. Minimum balance of 500 must be maintained.
Balance: 600.0

--- Current Account ---
Depositing 500...
Balance: 500.0

Withdrawing 400...
Balance: 600.0

Withdrawing 200...
Withdrawal denied. Minimum balance of 500 must be maintained.
Balance: 600.0

--- Current Account ---
Depositing 500...
Balance: 500.0

Withdrawing 1300...
Balance: -800.0

Withdrawing 300...
Withdrawal denied. Overdraft limit exceeded.
Balance: -800.0

--- Invalid Deposit ---
Depositing -100...
Error: Deposit amount cannot be negative.

--- Invalid Withdrawal ---
Withdrawing -500...
Error: Withdrawal amount cannot be negative.
```

---

## 📌 Optional Challenge

1. Add a **transfer money** feature where one account can transfer money to another.
    - Validate the withdrawal from the source account before depositing into the destination account.
    - Handle exceptions for insufficient balance and invalid amounts.

2. Add a **transaction history** feature, where every transaction (deposit, withdrawal) is recorded and displayed to the user.
---

## ✅ Deliverables

1. `AccountOperations.java` – Interface file
2. `InvalidDepositAmountException.java` – Custom exception for invalid deposit amounts
3. `InsufficientBalanceException.java` – Custom exception for insufficient balance
4. `InvalidWithdrawalAmountException.java` – Custom exception for invalid withdrawal amounts
5. `BankAccount.java` – Abstract class
6. `SavingsAccount.java` – Concrete subclass
7. `CurrentAccount.java` – Concrete subclass
8. `Main.java` – Test class

---

## 🧠 Tips

- Use `super()` in constructors to initialize superclass fields.
- Validate that deposits are positive numbers, and use exceptions to handle invalid input.
- Use `try-catch` blocks in your `Main` class to handle and display exceptions.
- Ensure your `withdraw()` method is implemented correctly to handle different account types' rules.
- Keep your code modular and readable.




