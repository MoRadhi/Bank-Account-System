abstract class BankAccount {
  private String accountHolder;
  private double balance;
  
  public BankAccount(String accountHolder, double balance) {
    this.accountHolder = accountHolder;
    this.balance = balance;
  }

  public String getAccountHolder() {
    return accountHolder;
  }
  public void setAccountHolder(String accountHolder) {
    this.accountHolder = accountHolder;
  }
  public double getBalance() {
    return balance;
  }
  public void setBalance(double balance) {
    this.balance = balance;
  }
  
  abstract double withdraw(double amount);

  public void deposit(double amount) {
    this.balance += amount;
  }
  public void displayBalance() {
    System.out.println("Current balance: " + this.balance);
  }
}