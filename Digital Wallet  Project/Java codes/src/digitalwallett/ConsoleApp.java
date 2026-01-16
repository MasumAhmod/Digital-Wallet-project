package digitalwallett;

public class ConsoleApp {

    public static void start() {

        DBManager db = new DBManager();

        // Directly fetch first ACTIVE wallet
        DigitalWallet wallet = db.getFirstActiveWallet();

        if (wallet == null) {
            System.out.println("No ACTIVE wallet found in database!");
            return;
        }

        System.out.println("=================================");
        System.out.println(" Welcome to Digital Wallet System ");
        System.out.println("=================================");
        System.out.println("Owner   : " + wallet.getOwnerName());
        System.out.println("WalletID: " + wallet.getWalletID());

        WalletService service = new WalletService();
        service.run(wallet);
    }
}
