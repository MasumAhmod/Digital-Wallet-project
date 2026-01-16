package digitalwallett;

import java.sql.*;
import java.util.Vector;

public class DBManager {

    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/DigitalWallet?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "*****"; // 🔴 PASSWORD

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    // Load all wallets
    public Vector<DigitalWallet> getAllWallets() {
        Vector<DigitalWallet> list = new Vector<>();
        String sql = """
            SELECT w.walletID, u.OwnerName, w.Balance, w.Status
            FROM wallets w JOIN users u ON w.UserID = u.UserID
        """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new DigitalWallet(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getString(4)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Get first ACTIVE wallet
    public DigitalWallet getFirstActiveWallet() {
        String sql = """
            SELECT w.walletID, u.OwnerName, w.Balance, w.Status
            FROM wallets w
            JOIN users u ON w.UserID = u.UserID
            WHERE w.Status='ACTIVE'
            LIMIT 1
        """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return new DigitalWallet(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getString(4)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Update balance
    public void updateBalance(int walletID, double balance) throws SQLException {
        String sql = "UPDATE wallets SET Balance=? WHERE walletID=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, balance);
            ps.setInt(2, walletID);
            ps.executeUpdate();
        }
    }

    // Log transaction with receiver phone
    public void logTransaction(int sender, Integer receiverWalletID, String type,
                               double amount, String desc, String receiverPhone) throws SQLException {

        String sql = """
            INSERT INTO transactions
            (sender_wallet_id, receiver_wallet_id, receiver_phone, TrxType, TrxAmount, Description)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, sender);
            if (receiverWalletID == null) ps.setNull(2, Types.INTEGER);
            else ps.setInt(2, receiverWalletID);

            if (receiverPhone == null) ps.setNull(3, Types.VARCHAR);
            else ps.setString(3, receiverPhone);

            ps.setString(4, type);
            ps.setDouble(5, amount);
            ps.setString(6, desc);

            ps.executeUpdate();
        }
    }

    // Get transactions
    public Vector<Vector<String>> getTransactions(int walletID) {
        Vector<Vector<String>> data = new Vector<>();
        String sql = """
            SELECT TrxID, TrxType, TrxAmount, TrxDate, TrxTime, TrxStatus, Description, receiver_phone
            FROM transactions
            WHERE sender_wallet_id=? OR receiver_wallet_id=?
            ORDER BY TrxID DESC
        """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, walletID);
            ps.setInt(2, walletID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Vector<String> row = new Vector<>();
                for (int i = 1; i <= 7; i++)
                    row.add(rs.getString(i));

                // receiver_phone
                String phone = rs.getString(8);
                row.add(phone != null ? phone : "");

                data.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}
