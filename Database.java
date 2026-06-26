package firstbankuganda.bankaccountform;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Database {

    private static final String DB_URL =
            "jdbc:ucanaccess://library/BankDatabase.accdb";

    public static void saveAccount(
            String accountNumber,
            String firstName,
            String lastName,
            String nin,
            String email,
            String phone,
            String accountType,
            String branch,
            double deposit
    ) {

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DriverManager.getConnection(DB_URL);

            String sql =
                    "INSERT INTO Accounts " +
                    "(AccountNumber, FirstName, LastName, NIN, Email, Phone, AccountType, Branch, Deposit) " +
                    "VALUES (?,?,?,?,?,?,?,?,?)";

            ps = conn.prepareStatement(sql);

            ps.setString(1, accountNumber);
            ps.setString(2, firstName);
            ps.setString(3, lastName);
            ps.setString(4, nin);
            ps.setString(5, email);
            ps.setString(6, phone);
            ps.setString(7, accountType);
            ps.setString(8, branch);
            ps.setDouble(9, deposit);

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}