# Mini ATM System (Java Console Application)

## 📖 Introduction
Mini Bank System is a simple Java console-based application that simulates basic banking operations.
This project is built to practice **Core Java**, **Object-Oriented Programming (OOP)**, **input handling**, and **basic validation logic**.

The application follows a clear separation of concerns using `model`, `service`, and `util` packages, similar to real-world backend systems.

---

## 🎯 Features
- Create a bank account
- Deposit money into the account
- Withdraw money from the account
- View current account balance
- Input validation and error handling
- Console-based menu system

---

## 🛠️ Technologies Used
- Java (Core Java)
- IntelliJ IDEA
- Object-Oriented Programming (OOP)
- Console I/O (Scanner)
- Java Utility Classes

---
## 📂 Project Structure
```
Mini-bank-system/
├── src/
│ ├── model/
│ │ ├── Account.java
│ │ └── Customer.java
│ │
│ ├── service/
│ │ ├── AccountService.java
│ │ └── BankService.java
│ │
│ ├── util/
│ │ ├── InputUtil.java
│ │ └── ValidationUtil.java
│ │
│ └── Main.java
│
├── out/
├── .idea/
├── .gitignore
├── Mini-ATM-system.iml
└── README.md
```
---

## 🧩 Component Description

### 🔹 model package
- **Account**
    - Stores account number, account holder name, and balance.
    - Responsible only for data (POJO).

- **Customer**
    - Represents a bank customer.
    - Each customer is associated with one account.

---

### 🔹 service package
- **AccountService**
    - Handles core business logic:
        - Create account
        - Deposit
        - Withdraw
        - Show balance
    - Ensures an account exists before performing transactions.

- **BankService**
    - Controls the application flow.
    - Displays menu options.
    - Handles user choices and calls corresponding services.

---

### 🔹 util package
- **InputUtil**
    - Handles safe input from the console.
    - Fixes Scanner buffer issues when mixing numeric and string inputs.

- **ValidationUtil**
    - Validates:
        - Account number format
        - Account holder name
    - Centralizes validation logic for reuse across services.

---

## ▶️ How to Run the Project

### Step 1: Clone the repository
```bash
git clone https://github.com/your-username/mini-bank-system.git
```
### Step 2: Open with IntelliJ IDEA

- Open IntelliJ IDEA

- Choose Open

- Select the project folder

### Step 3: Run the application

- Run Main.java

- Follow the menu displayed in the console


## 🧪 Sample Console Output
```
_______Please select the service below______
1. Create Account
2. Deposit
3. Withdraw
4. View Balance
0. Exit
____________________________________________
1
Enter account number: 12345678
Enter your name: Duy

Account Created Successfully!
Account Number: 12345678
Account Holder: Duy

_______Please select the service below______
1. Create Account
2. Deposit
3. Withdraw
4. View Balance
0. Exit
____________________________________________
2
Enter amount: 100000
Deposit Complete! Please check your account balance before leaving!

_______Please select the service below______
1. Create Account
2. Deposit
3. Withdraw
4. View Balance
0. Exit
____________________________________________
3
Enter amount: 300
Withdraw Complete!
Please take your card first, then take money from the receiving area below!

_______Please select the service below______
1. Create Account
2. Deposit
3. Withdraw
4. View Balance
0. Exit
____________________________________________
4
Balance: 99,700 VND

_______Please select the service below______
1. Create Account
2. Deposit
3. Withdraw
4. View Balance
0. Exit
____________________________________________
0
Thank you for using Mini ATM System!
```


## 🚀 Future Improvements

- Support multiple accounts

- Add login and authentication

- Store data using files or database

- Implement transaction history

- Convert to REST API using Spring Boot