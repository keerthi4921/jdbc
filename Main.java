import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    static final Scanner sc = new Scanner(System.in);
    static final EmployeeService service = new EmployeeService();

    static int readInt(String prompt) {
        System.out.print(prompt);
        int n = Integer.parseInt(sc.nextLine().trim());

        if (n <= 0) {
            throw new IllegalArgumentException(
                "Enter a positive number."
            );
        }
        return n;
    }

    static double readSalary() {
        System.out.print("Enter salary: ");
        double salary = Double.parseDouble(sc.nextLine().trim());

        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException(
                "Enter a valid non-negative salary."
            );
        }
        return salary;
    }

    static String readText(String prompt) {
        System.out.print(prompt);
        String value = sc.nextLine().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException(
                "Input cannot be empty."
            );
        }
        return value;
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            try {
                int choice = readInt("Enter your choice: ");

                switch (choice) {
                    case 1: {
                        int id = readInt("Enter employee ID: ");
                        String name = readText("Enter name: ");
                        String dept = readText("Enter department: ");
                        double salary = readSalary();

                        service.add(new Employee(id, name, dept, salary));
                        break;
                    }

                    case 2:
                        service.viewAll();
                        break;

                    case 3:
                        service.search(readInt("Enter employee ID: "));
                        break;

                    case 4: {
                        int id = readInt("Enter employee ID: ");
                        String name = readText("Enter new name: ");
                        String dept = readText("Enter new department: ");
                        service.updateDetails(id, name, dept);
                        break;
                    }

                    case 5: {
                        int id = readInt("Enter employee ID: ");
                        service.updateSalary(id, readSalary());
                        break;
                    }

                    case 6:
                        service.delete(readInt("Enter employee ID: "));
                        break;

                    case 7:
                        service.byDepartment(
                            readText("Enter department: ")
                        );
                        break;

                    case 8:
                        service.highestPaid();
                        break;

                    case 9:
                        service.averageSalary();
                        break;

                    case 10:
                        System.out.println("Program closed.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
        }
    }
}