public class Employee {

    int id;
    String name;
    String department;
    double salary;

    public Employee(int id, String name,
                    String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public void display() {
        System.out.println(
            id + " | " + name + " | " +
            department + " | " + salary
        );
    }
}