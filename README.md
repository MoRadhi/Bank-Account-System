# Simple Bank Account System 🏦

A Java-based project demonstrating the core pillars of **Object-Oriented Programming (OOP)**: Abstraction, Inheritance, Encapsulation, and Polymorphism. The system manages different types of bank accounts with specific rules for withdrawals.

## 🌟 OOP Concepts Implemented

### 1. Abstraction

Utilized an `abstract class BankAccount` to define a blueprint for all account types. It includes the abstract method `withdraw(double amount)`, forcing subclasses to implement their own specific logic.

### 2. Encapsulation

Data is protected using `private` access modifiers for `accountHolder` and `balance`. Interaction with this data is strictly managed through public **getters and setters**, ensuring data integrity and validation.

### 3. Inheritance

Created a hierarchy where `SavingsAccount` and `CurrentAccount` extend the base `BankAccount` class, reusing the common constructor and methods while adding specialized behavior.

### 4. Polymorphism

Demonstrated in the `Main` class by using a parent reference (`BankAccount`) to point to a child object (`SavingsAccount`). The program determines which `withdraw` logic to execute at runtime based on the actual object type.

## 🛠️ Project Structure

- **`BankAccount` (Abstract)**: Base class containing account holder details and shared methods like `deposit()` and `displayBalance()`.
- **`SavingsAccount`**: A specialized account that requires a `minBalance` to be maintained during withdrawals.
- **`CurrentAccount`**: A standard account allowing withdrawals as long as sufficient funds exist.
- **`Main`**: The entry point that simulates transactions and displays account states.

## 🚀 How to Run

### Installation & Execution

1. **Clone the repository:**

```bash
git clone [https://github.com/moradhi/bank-account-system.git]
```

2. **Compile the project:**

```bash
javac *.java
```

3. **Run the application:**

```bash
java Main
```

## 📊 Sample Output

```bash
Savings Account:
Current balance: 1000.0
Withdrawal successful, amount withdrawn: 300.0
Current balance: 700.0
Cannot withdraw. Minimum balance requirement not met.

Current Account:
Current balance: 500.0
Withdrawal successful, amount withdrawn: 200.0
Current balance: 300.0
Insufficient funds.

Generic Bank Account (Savings):
Current balance: 1500.0
Withdrawal successful, amount withdrawn: 900.0
Current balance: 600.0
```
