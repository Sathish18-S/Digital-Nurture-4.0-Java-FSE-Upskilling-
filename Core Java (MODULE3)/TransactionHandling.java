import java.sql.*;

public class TransactionHandling {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:sample.db";
        try (Connection c = DriverManager.getConnection(url)) {
            c.setAutoCommit(false);
            try (PreparedStatement debit = c.prepareStatement("UPDATE accounts SET balance=balance-? WHERE id=?"); PreparedStatement credit = c.prepareStatement("UPDATE accounts SET balance=balance+? WHERE id=?")) {
                debit.setInt(1,100);
                debit.setInt(2,1);
                debit.executeUpdate();
                credit.setInt(1,100);
                credit.setInt(2,2);
                credit.executeUpdate();
                c.commit();
            } catch (SQLException ex) {
                c.rollback();
                System.out.println(ex.getMessage());
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
