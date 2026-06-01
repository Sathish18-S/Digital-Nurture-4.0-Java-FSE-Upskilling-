import java.sql.*;

public class BasicJDBCConnection {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:sample.db";
        String query = "SELECT name FROM students";
        try (Connection conn = DriverManager.getConnection(url); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) System.out.println(rs.getString(1));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
