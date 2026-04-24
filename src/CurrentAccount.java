public class CurrentAccount extends BankAccount {
  //No minimum balance required
  public CurrentAccount(String accountHolder, double balance) {
    super(accountHolder, balance);
  }

  @Override
  double withdraw(double amount) {
    if (amount > getBalance()) {
      System.out.println("Insufficient funds.");
      return 0;
    }
    setBalance(getBalance() - amount);
    System.out.println("Withdrawal successful, amount withdrawn: " + amount);
    return amount;
  }
}
