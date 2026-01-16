package digitalwallett;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.Vector;

public class WalletService {

    private DBManager db = new DBManager();
    private Scanner sc = new Scanner(System.in);

    public void run(DigitalWallet wallet) {

        while (true) {
            System.out.println("\n==== DIGITAL WALLET ====");
            System.out.println("Owner   : " + wallet.getOwnerName());
            System.out.println("Balance : " + wallet.getBalance());
            System.out.println("1. Add Money");
            System.out.println("2. Withdraw");
            System.out.println("3. Send Money");
            System.out.println("4. View Transactions");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int ch;
            try {
                ch = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            try {
                switch (ch) {
                    case 1 -> addMoney(wallet);
                    case 2 -> withdraw(wallet);
                    case 3 -> sendMoney(wallet);
                    case 4 -> showTransactions(wallet);
                    case 0 -> {
                        System.out.println("Thank you for using Digital Wallet!");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    // ---------------- ADD MONEY ----------------
    private void addMoney(DigitalWallet w) throws SQLException {
        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        if (amt <= 0) {
            System.out.println("Amount must be positive.");
        }

        double newBal = w.getBalance() + amt;

        db.updateBalance(w.getWalletID(), newBal);
        db.logTransaction(w.getWalletID(), null, "ADD", amt, "Cash Add", null);

        w.setBalance(newBal);
        System.out.println("Money added successfully!");
    }

    // ---------------- WITHDRAW ----------------
    private void withdraw(DigitalWallet w) throws SQLException {
        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        if (amt <= 0) {
            System.out.println("Please Enter a valid amount");
            System.out.println("Thank you");
            return;
        }

        if (amt > w.getBalance()) {
            System.out.println("Error!!");
            System.out.println("Insufficient Balance");
            return;
        }

        double newBal = w.getBalance() - amt;

        db.updateBalance(w.getWalletID(), newBal);
        db.logTransaction(w.getWalletID(), null, "WITHDRAW", amt, "Withdraw", null);

        w.setBalance(newBal);
        System.out.println("Withdraw successful!");
    }

    // ---------------- SEND MONEY ----------------
    private void sendMoney(DigitalWallet w) throws SQLException {
        System.out.print("Receiver Phone: ");
        String phone = sc.next();

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        if (amt <= 0) {
            System.out.println("Error: Amount must be positive.");
            return;
        }

        if (amt > w.getBalance()) {
            System.out.println("Error: Insufficient balance!");
            System.out.println("Available balance: " + w.getBalance());
            return;
        }

        double newBal = w.getBalance() - amt;

        db.updateBalance(w.getWalletID(), newBal);
        db.logTransaction(w.getWalletID(), null, "SEND", amt, "Sent to " + phone, phone);

        w.setBalance(newBal);
        System.out.println("Money sent successfully!");
    }

    // ---------------- TRANSACTIONS ----------------
    private void showTransactions(DigitalWallet w) {
        Vector<Vector<String>> list = db.getTransactions(w.getWalletID());

        System.out.println("\n--- TRANSACTIONS ---");
        if (list.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Vector<String> row : list) {
            System.out.println(row);
        }
    }
}
