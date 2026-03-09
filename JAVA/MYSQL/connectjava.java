package MYSQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connectjava {
    private static final String URL = "jdbc:mysql://localhost:3306/company_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";     // change if needed
    private static final String PASS = ""; // set securely

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    public static void connectionCheck() {
        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connection successful");
        } catch (SQLException e) {
            System.out.println("Connection failed");
            e.printStackTrace();
        }
    }
    public static void main (String args[]) {
        connectjava.connectionCheck();
    }
}