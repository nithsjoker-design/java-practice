package MYSQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Db {

    public boolean updateEmployeeById(int id, String firstName, String lastName,
                                      String email, double salary, String department) {
        String sql = """
            UPDATE employees
               SET first_name = ?,
                   last_name  = ?,
                   email      = ?,
                   salary     = ?,
                   department = ?
             WHERE id = ?
        """;

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false); // start transaction

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, email);
            ps.setDouble(4, salary);
            ps.setString(5, department);
            ps.setInt(6, id);

            int rows = ps.executeUpdate();
            conn.commit();
            return rows == 1;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}