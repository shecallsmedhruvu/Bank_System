<div align="center">

```
 ____              _      ____            _
| __ )  __ _ _ __ | | __ / ___| _   _ ___| |_ ___ _ __ ___
|  _ \ / _` | '_ \| |/ / \___ \| | | / __| __/ _ \ '_ ` _ \
| |_) | (_| | | | |   <   ___) | |_| \__ \ ||  __/ | | | | |
|____/ \__,_|_| |_|_|\_\ |____/ \__, |___/\__\___|_| |_| |_|
                                 |___/
```

### A console-based Banking Application built in Java

<br>

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigm-OOP-6A0DAD?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Active-2ea44f?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)
![PRs](https://img.shields.io/badge/PRs-Welcome-brightgreen?style=for-the-badge)

<br>

[Features](#-features) • [Demo](#-demo) • [Getting Started](#-getting-started) • [Project Structure](#-project-structure) • [How It Works](#-how-it-works) • [Contributing](#-contributing)

</div>

---

## Overview

**BankSystem** is a terminal-based banking application written in pure Java. It simulates real-world banking operations — creating accounts, depositing and withdrawing money, transferring funds between accounts, and viewing full transaction history — all from a clean interactive console menu.

Built as a learning project to demonstrate core **Object-Oriented Programming** principles including inheritance, encapsulation, and polymorphism.

---

## Features

| Feature | Description |
|---|---|
| **Normal Account** | Create a standard bank account with an initial deposit |
| **Savings Account** | Create an account with a configurable annual interest rate |
| **Deposit** | Add funds to any account |
| **Withdraw** | Withdraw funds with balance validation |
| **Transfer** | Move funds between two accounts seamlessly |
| **Balance Check** | View current balance for any account |
| **Transaction History** | Full chronological log of every operation |
| **List All Accounts** | Overview of every account in the bank |
| **Monthly Interest** | Apply monthly compounded interest to savings accounts |
| **Yearly Projection** | See projected balance after one year of interest |

---

## Demo

```
========================================
       WELCOME TO DHRUV'S BANK
========================================

========================================
             DHRUV'S BANK
========================================
  1. Create Normal Account
  2. Create Savings Account
  3. Deposit Money
  4. Withdraw Money
  5. Transfer Between Accounts
  6. Check Balance
  7. Transaction History
  8. List All Accounts
  9. Exit
========================================
Enter your choice: 1

Enter owner name: Dhruv
Enter initial deposit (Rs.): 5000

Account created!
Owner  : Dhruv
AccNo  : ACC3742
Balance: Rs.5000.0
```

---

## Getting Started

### Prerequisites

- Java **17** or higher installed
- A terminal / command prompt

Check your Java version:
```bash
java -version
```

### Installation

**1. Clone the repository**
```bash
git clone https://github.com/your-username/BankSystem.git
cd BankSystem
```

**2. Compile all source files**
```bash
javac src/*.java -d out/
```

**3. Run the application**
```bash
java -cp out/ Main
```

---

## Project Structure

```
BankSystem/
│
├── src/
│   ├── Main.java            # Entry point — menu loop & user interaction
│   ├── Bank.java            # Core bank logic — manages all accounts
│   ├── BankAccount.java     # Base account class — deposit, withdraw, history
│   └── SavingsAccount.java  # Extends BankAccount — interest logic
│
├── .github/
│   ├── workflows/
│   │   └── build.yml        # GitHub Actions — auto compile on push
│   └── ISSUE_TEMPLATE/
│       ├── bug_report.md    # Bug report template
│       └── feature_request.md
│
├── .gitignore
├── LICENSE
└── README.md
```

---

## How It Works

### Class Diagram

```
         +---------------------+
         |        Bank         |
         |---------------------|
         | - bankName: String  |
         | - accounts: List    |
         |---------------------|
         | + createAccount()   |
         | + createSavings()   |
         | + findAccount()     |
         | + transfer()        |
         | + listAllAccounts() |
         +----------+----------+
                    |  manages
         +----------v----------+
         |     BankAccount     |
         |---------------------|
         | - ownerName: String |
         | - accountNumber     |
         | - balance: double   |
         | - history: List     |
         |---------------------|
         | + deposit()         |
         | + withdraw()        |
         | + printHistory()    |
         | + checkBalance()    |
         +----------^----------+
                    |  extends
         +----------+-----------+
         |   SavingsAccount     |
         |----------------------|
         | - interestRate       |
         |----------------------|
         | + addMonthlyInt()    |
         | + showProjection()   |
         +----------------------+
```

### OOP Concepts Used

- **Encapsulation** — All fields are `private`/`final`; exposed only through getters
- **Inheritance** — `SavingsAccount` extends `BankAccount`, reusing all base logic
- **Abstraction** — `Bank` class hides account management complexity from `Main`
- **Polymorphism** — `SavingsAccount` objects stored and iterated as `BankAccount`

---

## Concepts Practised

- Java Classes & Objects
- Constructors & Method Overloading
- Inheritance & `super` keyword
- `ArrayList` & iteration
- Input handling with `Scanner`
- String formatting with `String.format()`
- Immutability with `final` fields

---

## Contributing

Contributions are welcome! Here's how:

1. **Fork** the repository
2. Create a new branch: `git checkout -b feature/your-feature-name`
3. Make your changes and commit: `git commit -m "Add: your feature"`
4. Push to your fork: `git push origin feature/your-feature-name`
5. Open a **Pull Request**

Please use the issue templates for bug reports and feature requests.

---

## Roadmap

- [ ] File-based persistence (save/load accounts from `.txt` or `.csv`)
- [ ] Login system with PIN authentication
- [ ] Fixed Deposit account type
- [ ] Admin mode to view all accounts and total bank balance
- [ ] Unit tests with JUnit

---

## License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

---

<div align="center">

Made by **Dhruv**

*If you found this helpful, consider giving it a star!*

</div>
