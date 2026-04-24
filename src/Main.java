public class Main {
  public static void main(String[] args) {
    SavingsAccount savings = new SavingsAccount("Alice", 1000, 200);
    CurrentAccount current = new CurrentAccount("Bob", 500);
    BankAccount account = new SavingsAccount("Charlie", 1500, 300);

    System.out.println("Savings Account:");
    savings.displayBalance();
    savings.withdraw(300);
    savings.displayBalance();
    savings.withdraw(600); // Should fail due to minimum balance

    System.out.println("\nCurrent Account:");
    current.displayBalance();
    current.withdraw(200);
    current.displayBalance();
    current.withdraw(400); // Should fail due to insufficient funds


    System.out.println("\nGeneric Bank Account (Savings):");
    account.displayBalance();
    account.withdraw(900);
    account.displayBalance();
}
}
