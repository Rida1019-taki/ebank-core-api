<div align="center">

# 🏦 E-Bank Core System
### Core Banking & Account Management Engine in Java

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![OOP](https://img.shields.io/badge/Paradigm-Object--Oriented-blue?style=for-the-badge)](https://en.wikipedia.org/wiki/Object-oriented_programming)
[![Design](https://img.shields.io/badge/Pattern-Clean_Architecture-brightgreen?style=for-the-badge)](#-architecture--class-design)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

<p align="center">
  A robust core banking engine modeling client onboarding, multi-tier account lifecycle (Checking & Savings), balance transactions, and financial auditing using fundamental Object-Oriented Programming (OOP) paradigms.
</p>

[System Architecture](#-system-architecture) • [Class Hierarchy](#-class-hierarchy) • [Banking Operations](#-banking-operations) • [Getting Started](#-getting-started) • [Author](#-author)

</div>

---

## 📌 Overview

The **E-Bank Core Engine** simulates the foundational ledger and transaction mechanics of modern financial institutions. Built with clean Java, the project enforces strict transactional integrity, domain encapsulation, and polymorphism across varying account instruments (e.g., standard checking accounts vs. yield-generating savings accounts).

---

## 💡 Key Architectural Pillars

- 🧬 **Inheritance & Hierarchy:** `Person` acts as an extensible root entity inherited by `Client`, decoupling personal identity from financial metadata.
- 🔄 **Polymorphic Accounts:** Base `Account` (Checking / Compte Courant) dynamically extended by `SavingsAccount` (Compte Épargne) with custom interest rate (`tauxInteret`) calculations.
- 🛡️ **Encapsulation & Validation:** Guard rails around critical financial operations, ensuring withdrawal thresholds do not exceed available balances and validating inputs.
- 📊 **Bank Central Ledger:** A centralized `Bank` coordinator managing relationship mappings between customers and multi-currency/multi-account portfolios.

---

## 🏗️ System Architecture

```mermaid
classDiagram
    class Person {
        -int identifiant
        -String nomComplet
        +getNomComplet() String
        +getIdentifiant() int
    }

    class Client {
        -int nbClient
        +getNbClient() int
    }

    class Account {
        -String nbAccount
        -double solde
        -Client client
        +getSolde() double
        +setSolde(double solde)
        +getTypeCompte() String
    }

    class SavingsAccount {
        -double tauxInteret
        +getTypeCompte() String
    }

    class Bank {
        -String nomDeBank
        -String adress
        -List~Client~ client
        -List~Account~ account
        +AfficherLesComptes()
        +AjouterClient(Client c)
        +CreationDeCompteBancaire(Account compte)
        +consulterSolde(String numeroCompte)
        +Deposer(String accNum, double montant)
        +Retrait(String accNum, double montant)
        +supprimerUnCompte()
    }

    Person <|-- Client : Inheritance
    Account <|-- SavingsAccount : Polymorphism
    Bank o-- Client : Aggregates
    Bank o-- Account : Aggregates
    Account --> Client : Belongs to
```

---

## ⚙️ Core Banking Capabilities

```mermaid
flowchart LR
    Start([User Interaction]) --> CLI{Banking Menu}
    
    CLI -->|Option 1| View["Display Accounts (Courant & Épargne)"]
    CLI -->|Option 2| NewClient["Register New Client"]
    CLI -->|Option 3| CreateAccount["Open Checking Account"]
    CLI -->|Option 4| Balance["Check Account Balance"]
    CLI -->|Option 5| Deposit["Credit Account (Dépôt)"]
    CLI -->|Option 6| Withdraw["Debit Account (Retrait)"]
    CLI -->|Option 7| Delete["Close/Delete Account"]
    CLI -->|Option 8| Savings["Open Yield Savings Account"]
```

### 1. Account Types Supported
* **Checking Account (`Account`):** Designed for high-frequency day-to-day liquidity transactions.
* **Savings Account (`SavingsAccount`):** Capital-accruing account with custom interest rate yields (`tauxInteret`).

### 2. Transaction Integrity Rules
* **Deposit (`Deposer`):** Validates that `montant > 0`, adds funds to the target ledger, and updates balance state in real time.
* **Withdrawal (`Retrait`):** Enforces overdraft protection (`montant < solde && montant > 0`) before authorizing debit.
* **Account Lookup:** Safe identification of accounts and clients by unique account numbers and client identifiers.

---

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK) 17 or higher**
* Any Java-compatible IDE (IntelliJ IDEA, Eclipse, VS Code) or command-line terminal

### Compiling & Running via CLI

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Rida1019-taki/ebank-core-api.git
   cd ebank-core-api
   ```

2. **Compile the source files:**
   ```bash
   javac -d bin src/*.java
   ```

3. **Run the Bank Terminal Application:**
   ```bash
   java -cp bin Main
   ```

---

## 🖥️ Interactive Console Interface

When running `Main.java`, users interact with an automated teller & bank manager console:

```text
==================================================
           BIENVENUE A LA BANQUE CENTRALE
==================================================
[1] Afficher tous les comptes bancaires
[2] Ajouter un nouveau client
[3] Créer un compte bancaire courant
[4] Consulter le solde d'un compte
[5] Effectuer un dépôt d'argent
[6] Effectuer un retrait d'argent
[7] Supprimer un compte bancaire
[8] Créer un compte d'épargne avec taux d'intérêt
[0] Quitter le système
--------------------------------------------------
Choisissez une opération :
```

---

## 👨‍💻 Author

**Rida Taki**  
*Full Stack & Mobile Developer | Java, Spring Boot, React, Flutter*

- 🌐 **Portfolio:** [www.ridataki.dev](https://www.ridataki.dev/)
- 💼 **LinkedIn:** [linkedin.com/in/rida-taki-bb44a8350](https://www.linkedin.com/in/rida-taki-bb44a8350)
- 🐙 **GitHub:** [@Rida1019-taki](https://github.com/Rida1019-taki)
- ✉️ **Email:** [takirida72@gmail.com](mailto:takirida72@gmail.com)

---

<div align="center">
  <sub>Built with ❤️ by Rida Taki. If you found this repository useful, consider giving it a ⭐!</sub>
</div>
