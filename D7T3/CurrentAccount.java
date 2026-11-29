public class CurrentAccount extends BankAccount {
    public CurrentAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.01;
    }
}

