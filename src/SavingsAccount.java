public class SavingsAccount extends BankAccount {
  //Must contain minimum balance

  private double minBalance;
  public SavingsAccount(String accountHolder, double balance, double minBalance) {
    super(accountHolder, balance);
    this.minBalance = minBalance;
  }

  @Override
  double withdraw(double amount) {
    if (amount >= getBalance()) {
      System.out.println("Insufficient funds.");
      return 0;
    } else if (getBalance() - amount < this.minBalance) {
      System.out.println("Cannot withdraw. Minimum balance requirement not met.");
      return 0;
    }
    setBalance(getBalance() - amount);
      System.out.println("Withdrawal successful, amount withdrawn: " + amount);
    return amount;
  }
}
