# ☕ FinSafe Transaction Validator

## 📌 Project Description

FinSafe is a console-based Java application that simulates a basic banking system.
It allows users to perform transactions like deposit, withdrawal, and view transaction history while ensuring proper validation and error handling.

---

## 🎯 Objectives

* Validate transactions against available balance
* Prevent overdraft using custom exception
* Maintain transaction history
* Demonstrate core Java OOP concepts

---

## 🚀 Features

* 💰 Deposit money into account
* 💸 Withdraw money with validation
* ⚠️ Custom exception for insufficient funds
* 📊 View current account balance
* 🧾 Mini statement (last 5 transactions)
* 🔁 Menu-driven user interaction

---

## 🛠️ Technologies Used

* Java (Core Java)
* OOP Concepts (Encapsulation, Exception Handling)
* ArrayList (for transaction history)

---

## 🧠 Concepts Implemented

* Encapsulation → Private variables inside Account class
* Custom Exception → `InSufficientFundsException`
* Validation Logic → `processTransaction()` method
* Collection Framework → ArrayList for storing transactions

---

## ▶️ How to Run

### Using Eclipse:

1. Create a Java Project
2. Create a class named `FinSafe`
3. Paste the code
4. Click Run ▶️

### Using Command Prompt:

```bash
javac FinSafe.java
java FinSafe
```

---

## 📷 Sample Output

```
=== Welcome to FinSafe ===
Enter Account Holder Name: Akash

1. Deposit
2. Withdraw
3. Check Balance
4. Mini Statement
5. Exit

Choose option: 1
Enter amount to deposit: 1000
Deposit successful!
```

---

## ⚠️ Error Handling

* Invalid amount → handled using `IllegalArgumentException`
* Insufficient balance → handled using custom exception

---

## 📁 Project Structure

```
FinSafeProject/
 └── src/
     └── com.finsafe/
         └── FinSafe.java
```

---

## 🎯 Conclusion

This project demonstrates how real-world financial transactions can be handled using Java with proper validation, exception handling, and modular design.

---

## 👤 Author

R.Jyothi kambika
