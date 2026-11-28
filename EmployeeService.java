import java.sql.SQLException;

public class EmployeeService {

    private final EmployeeDAO dao = new EmployeeDAO();

    public void message(int rows, String success) {
        if (rows > 0) {
            System.out.println(success);
        } else {
            System.out.println("No record changed.");
        }
    }

    public void add(Employee e) throws SQLException {
        message(dao.add(e), "Employee added successfully.");
    }

    public void viewAll() throws SQLException {
        dao.read("SELECT * FROM employees ORDER BY employee_id", null);
    }

    public void search(int id) throws SQLException {
        dao.read("SELECT * FROM employees WHERE employee_id = ?", id);
    }

    public void updateDetails(int id, String name, String dept)
            throws SQLException {
        message(dao.updateDetails(id, name, dept),
                "Employee details updated.");
    }

    public void updateSalary(int id, double salary)
            throws SQLException {
        message(dao.updateSalary(id, salary),
                "Salary updated.");
    }

    public void delete(int id) throws SQLException {
        message(dao.delete(id), "Employee deleted.");
    }

    public void byDepartment(String dept) throws SQLException {
        dao.read("SELECT * FROM employees WHERE department = ?", dept);
    }

    public void highestPaid() throws SQLException {
        dao.read(
            "SELECT * FROM employees " +
            "WHERE salary = (SELECT MAX(salary) FROM employees)",
            null
        );
    }

    public void averageSalary() throws SQLException {
        dao.averageSalary();
    }
}