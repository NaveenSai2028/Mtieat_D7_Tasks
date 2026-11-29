public class SavingsAccount extends BankAccount {
    public SavingsAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.04;
    }
}
