import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BankAccountDAO {
    public void insertAccount(BankAccount account) {
        String sql = "INSERT INTO bank_accounts (accountId, customerName, accountType, balance) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());

            if (ps.executeUpdate() > 0) {
                System.out.println("Account created successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public BankAccount getAccountById(int accountId) {
        String sql = "SELECT * FROM bank_accounts WHERE accountId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, accountId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("customerName");
                    String type = rs.getString("accountType");
                    double balance = rs.getDouble("balance");

                    if ("Savings".equalsIgnoreCase(type)) {
                        return new SavingsAccount(accountId, name, balance);
                    } else if ("Current".equalsIgnoreCase(type)) {
                        return new CurrentAccount(accountId, name, balance);
                    } else {
                        return new BankAccount(accountId, name, balance);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    public void updateBalance(int accountId, double newBalance) {
        String sql = "UPDATE bank_accounts SET balance = ? WHERE accountId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setInt(2, accountId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void deposit(int accountId, double amount) {
        BankAccount account = getAccountById(accountId);
        if (account != null && amount > 0) {
            double updatedBalance = account.getBalance() + amount;
            updateBalance(accountId, updatedBalance);
            System.out.println("Deposited " + amount + " successfully!");
        } else {
            System.out.println("Invalid account or deposit amount.");
        }
    }

    public void withdraw(int accountId, double amount) {
        BankAccount account = getAccountById(accountId);
        if (account != null && amount > 0 && account.getBalance() >= amount) {
            double updatedBalance = account.getBalance() - amount;
            updateBalance(accountId, updatedBalance);
            System.out.println("Withdrawn " + amount + " successfully!");
        } else {
            System.out.println("Insufficient balance or invalid account.");
        }
    }
}
