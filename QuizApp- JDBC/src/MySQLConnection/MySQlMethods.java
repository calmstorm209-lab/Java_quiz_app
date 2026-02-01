package MySQLConnection;

import java.sql.*;

public class MySQlMethods {

    private static final String url = "jdbc:mysql://localhost:3306/quizapp";
    private static final String user = "root";
    private static final String password = "";

    public boolean setUsers(String userName, String email, String passWord, String userRole, int score) {
        String query = "INSERT INTO users (user_name, email, password, user_role, score) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, userName);
            ps.setString(2, email);
            ps.setString(3, passWord);
            ps.setString(4, userRole);
            ps.setInt(5, score);

            int rows = ps.executeUpdate();
            return rows == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
