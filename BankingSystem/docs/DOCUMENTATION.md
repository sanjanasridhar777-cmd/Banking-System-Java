# Banking System Console Application – Documentation

## 1. Introduction

The Banking System Console Application is developed using Java. It provides basic banking operations through a menu-driven console interface.

The application helps users perform simple banking activities such as creating an account, depositing money, withdrawing money, and checking their balance.

## 2. Objectives

- To understand basic Java programming.
- To implement banking operations.
- To practice conditional statements and loops.
- To understand user input using the Scanner class.
- To develop a menu-driven console application.

## 3. System Requirements

### Hardware Requirements
- Computer or Laptop
- Minimum 4 GB RAM
- Keyboard and Monitor

### Software Requirements
- Operating System: Windows
- Programming Language: Java
- JDK: Java Development Kit
- IDE: Visual Studio Code

## 4. Module Description

### Module 1: Create Account
Allows the user to enter their name, account number, and initial deposit amount.

### Module 2: Deposit Money
Accepts a deposit amount and adds it to the existing account balance.

### Module 3: Withdraw Money
Allows the user to withdraw money if sufficient balance is available.

### Module 4: Check Balance
Displays the current available account balance.

### Module 5: Account Details
Displays the account holder's name, account number, and current balance.

### Module 6: Exit
Terminates the application.

## 5. Program Logic

1. Start the application.
2. Display the banking system menu.
3. Accept the user's choice.
4. Execute the selected operation using a switch statement.
5. Perform the requested banking operation.
6. Display the result.
7. Repeat the menu until the user selects Exit.
8. Stop the application.

## 6. Java Concepts Used

| Concept | Description |
|---|---|
| Scanner | Reads user input |
| Variables | Stores account information |
| String | Stores account holder name |
| Integer | Stores account number and choice |
| Double | Stores account balance |
| Switch | Selects banking operations |
| If-Else | Checks transaction conditions |
| Do-While | Repeats the menu |
| Arithmetic Operators | Calculates deposits and withdrawals |

## 7. Input and Output

### Input
- Account holder name
- Account number
- Initial deposit
- Deposit amount
- Withdrawal amount
- Menu choice

### Output
- Account creation confirmation
- Deposit confirmation
- Withdrawal confirmation
- Available balance
- Account details
- Exit message

## 8. Validation

The application performs basic validations:

- Deposit amount must be greater than zero.
- Withdrawal amount must be greater than zero.
- Withdrawal cannot exceed the available balance.
- Banking operations require an account to be created first.

## 9. Testing

| Test Case | Expected Result |
|---|---|
| Create account | Account created successfully |
| Deposit money | Balance increases |
| Withdraw money | Balance decreases |
| Withdraw excess amount | Error message displayed |
| Check balance | Current balance displayed |
| Exit | Application terminates |

## 10. Advantages

- Simple and user-friendly.
- Easy to understand.
- Performs basic banking operations.
- Demonstrates Java programming concepts.
- Suitable for beginners.

## 11. Limitations

- Supports only one account.
- No permanent data storage.
- No password or PIN authentication.
- No transaction history.
- No database connection.

## 12. Future Enhancements

- Add multiple bank accounts.
- Implement login authentication.
- Store account information using MySQL.
- Add transaction history.
- Develop a graphical user interface.

## 13. Conclusion

The Banking System Console Application successfully demonstrates basic banking operations using Java. This project provides practical knowledge of Java programming concepts and helps beginners understand how a simple banking application works.