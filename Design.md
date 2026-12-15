# Banking Management System: Design

## Class diagram
```mermaid
classDiagram
    class Transactable {
        <<interface>>
        +deposit(amount)
        +withdraw(amount)
    }
    class Account {
        <<abstract>>
        -String holder
        -double balance
        -List history
        +getHolder()
        +getBalance()
        +getHistory()
        #minimumBalance()*
    }
    Transactable <|.. Account
    Account <|-- SavingsAccount
    Account <|-- CurrentAccount
    BankingSystem ..> Account
```

## OOP concepts
- Encapsulation: private fields, read through getters
- Abstraction: abstract class Account and interface Transactable
- Inheritance: SavingsAccount and CurrentAccount extend Account
- Polymorphism: each account type overrides minimumBalance()

## Rules
- Amounts must be positive
- Minimum balance: Savings 500, Current 0
- History is kept in memory for one account per run
