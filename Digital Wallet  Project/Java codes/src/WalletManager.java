package digitalwallett;

import java.util.ArrayList;

public class WalletManager {

    private ArrayList<DigitalWallet> wallets = new ArrayList<>();

    public void addWallet(DigitalWallet wallet) {
        wallets.add(wallet);
    }

    public ArrayList<DigitalWallet> getWallets() {
        return wallets;
    }
}
