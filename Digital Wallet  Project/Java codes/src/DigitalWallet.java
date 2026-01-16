public class DigitalWallet {
    private final int walletID;
    private final String ownerName;
    private double balance;

    public DigitalWallet(int walletID, String ownerName, double balance) {
        this.walletID = walletID;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public int getWalletID() { return walletID; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    public void addMoney(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance)
            throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
    }

    public void sendMoney(DigitalWallet receiver, double amount) {
        if (amount <= 0 || amount > balance)
            throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
        receiver.balance += amount;
    }

    public void makeTrx(double amount) {
        if (amount <= 0 || amount > balance)
            throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
    }

    @Override
    public String toString() {
        return walletID + " - " + ownerName + " (Balance: " + balance + ")";
    }
}
