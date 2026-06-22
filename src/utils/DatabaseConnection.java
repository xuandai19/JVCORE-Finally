package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/phonestoredb";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456a@";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static Connection openConnection() throws SQLException {
        return getConnection();
    }

    // Kiểm tra kết nối khi khởi động chương trình
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null;
        } catch (SQLException e) {
            System.err.println("Không thể kết nối database: " + e.getMessage());
            return false;
        }
    }
}