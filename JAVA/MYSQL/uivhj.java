package MYSQL;

 boolean insertEmployee(String firstName, String lastName, String email,
                              double salary, String department) {
    String sql = """
        INSERT INTO employees (first_name, last_name, email, salary, department)
        VALUES (?, ?, ?, ?, ?)
    """;
    try (Connection conn = Db.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, firstName);
        ps.setString(2, lastName);
        ps.setString(3, email);
        ps.setDouble(4, salary);
        ps.setString(5, department);
        return ps.executeUpdate() == 1;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

public Employee findById(int id) {
    String sql = "SELECT id, first_name, last_name, email, salary, department FROM employees WHERE id = ?";
    try (Connection conn = Db.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        try (var rs = ps.executeQuery()) {
            if (rs.next()) {
                return new Employee(
                    rs.getInt("id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getDouble("salary"),
                    rs.getString("department")
                );
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}

public boolean deleteById(int id) {
    String sql = "DELETE FROM employees WHERE id = ?";
    try (Connection conn = Db.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        return ps.executeUpdate() == 1;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}