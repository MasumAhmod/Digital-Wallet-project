package digitalwallett;

public class DigitalWallet {

    private int walletID;
    private String ownerName;
    private double balance;
    private String status;

    public DigitalWallet(int walletID, String ownerName, double balance, String status) {
        this.walletID = walletID;
        this.ownerName = ownerName;
        this.balance = balance;
        this.status = status;
    }

    public int getWalletID() { return walletID; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public String getStatus() { return status; }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isActive() {
        return status.equalsIgnoreCase("ACTIVE");
    }
}
