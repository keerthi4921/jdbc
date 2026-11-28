import java.sql.*;

public class EmployeeDAO {

    public int add(Employee e) throws SQLException {
        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.id);
            ps.setString(2, e.name);
            ps.setString(3, e.department);
            ps.setDouble(4, e.salary);

            return ps.executeUpdate();
        }
    }

    public void read(String sql, Object value)
            throws SQLException {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (value instanceof Integer) {
                ps.setInt(1, (Integer) value);
            } else if (value instanceof String) {
                ps.setString(1, (String) value);
            }

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    found = true;

                    Employee e = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );

                    e.display();
                }

                if (!found) {
                    System.out.println("No employees found.");
                }
            }
        }
    }

    public int updateDetails(int id, String name,
                             String department)
            throws SQLException {

        String sql = "UPDATE employees SET employee_name = ?, " +
                     "department = ? WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, id);

            return ps.executeUpdate();
        }
    }

    public int updateSalary(int id, double salary)
            throws SQLException {

        String sql = "UPDATE employees SET salary = ? " +
                     "WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    public void averageSalary() throws SQLException {
        String sql = "SELECT AVG(salary) AS average FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                double avg = rs.getDouble("average");

                if (rs.wasNull()) {
                    System.out.println("No employees found.");
                } else {
                    System.out.printf("Average salary: %.2f%n", avg);
                }
            }
        }
    }
}