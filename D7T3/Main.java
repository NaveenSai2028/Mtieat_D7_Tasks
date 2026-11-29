import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        System.out.print("Enter Account ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Account Type (Savings/Current): ");
        String type = scanner.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = scanner.nextDouble();

        BankAccount account;
        if ("Savings".equalsIgnoreCase(type)) {
            account = new SavingsAccount(id, name, balance);
        } else {
            account = new CurrentAccount(id, name, balance);
        }

        dao.insertAccount(account);

        System.out.print("\nEnter Account ID to search: ");
        int searchId = scanner.nextInt();
        BankAccount fetched = dao.getAccountById(searchId);
        displayAccount(fetched);

        System.out.print("\nEnter Deposit Amount: ");
        double depAmount = scanner.nextDouble();
        dao.deposit(searchId, depAmount);
        displayAccount(dao.getAccountById(searchId));

        System.out.print("\nEnter Withdrawal Amount: ");
        double withAmount = scanner.nextDouble();
        dao.withdraw(searchId, withAmount);
        displayAccount(dao.getAccountById(searchId));

        scanner.close();
    }

    private static void displayAccount(BankAccount acc) {
        if (acc != null) {
            System.out.println(
                "ID: " + acc.getAccountId() +
                " | Name: " + acc.getCustomerName() +
                " | Type: " + acc.getAccountType() +
                " | Balance: " + acc.getBalance() +
                " | Calculated Interest: " + acc.calculateInterest()
            );
        } else {
            System.out.println("Account not found.");
        }
    }
}
