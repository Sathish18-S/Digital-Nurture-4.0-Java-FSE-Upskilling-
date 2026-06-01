import java.sql.*;

public class StudentDAO {
    private final String url = "jdbc:sqlite:sample.db";

    public void insert(int id,String name) throws SQLException {
        try (Connection c = DriverManager.getConnection(url); PreparedStatement p = c.prepareStatement("INSERT INTO students(id,name) VALUES(?,?)")) {
            p.setInt(1,id);
            p.setString(2,name);
            p.executeUpdate();
        }
    }

    public void update(int id,String name) throws SQLException {
        try (Connection c = DriverManager.getConnection(url); PreparedStatement p = c.prepareStatement("UPDATE students SET name=? WHERE id=?")) {
            p.setString(1,name);
            p.setInt(2,id);
            p.executeUpdate();
        }
    }
}
