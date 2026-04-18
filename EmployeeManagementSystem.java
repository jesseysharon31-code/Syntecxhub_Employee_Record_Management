import java.util.*;

// Employee Class
class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;
    private String email;

    public Employee(int id, String name, String department, double salary, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.email = email;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(double salary) { this.salary = salary; }

   
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Dept: " + department +
               ", Salary: " + salary + ", Email: " + email;
    }
}

// Main Management Class
public class EmployeeManagementSystem {
    private static Map<Integer, Employee> employeeMap = new HashMap<>();
    private static Set<String> emailSet = new HashSet<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    updateEmployee(sc);
                    break;
                case 4:
                    deleteEmployee(sc);
                    break;
                case 5:
                    searchEmployee(sc);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }

    // Add Employee
    private static void addEmployee(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        if (employeeMap.containsKey(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        if (emailSet.contains(email)) {
            System.out.println("Email already exists!");
            return;
        }

        Employee emp = new Employee(id, name, dept, salary, email);
        employeeMap.put(id, emp);
        emailSet.add(email);

        System.out.println("Employee added successfully!");
    }

    // View Employees
    private static void viewEmployees() {
        if (employeeMap.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Employee emp : employeeMap.values()) {
            System.out.println(emp);
        }
    }

    // Update Employee
    private static void updateEmployee(Scanner sc) {
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();

        if (!employeeMap.containsKey(id)) {
            System.out.println("Employee not found!");
            return;
        }

        Employee emp = employeeMap.get(id);

        sc.nextLine();
        System.out.print("Enter new Name: ");
        emp.setName(sc.nextLine());

        System.out.print("Enter new Department: ");
        emp.setDepartment(sc.nextLine());

        System.out.print("Enter new Salary: ");
        emp.setSalary(sc.nextDouble());

        System.out.println("Employee updated successfully!");
    }

    // Delete Employee
    private static void deleteEmployee(Scanner sc) {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        if (!employeeMap.containsKey(id)) {
            System.out.println("Employee not found!");
            return;
        }

        Employee emp = employeeMap.remove(id);
        emailSet.remove(emp.getEmail());

        System.out.println("Employee deleted successfully!");
    }

    // Search Employee
    private static void searchEmployee(Scanner sc) {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();

        Employee emp = employeeMap.get(id);

        if (emp == null) {
            System.out.println("Employee not found!");
        } else {
            System.out.println(emp);
        }
    }
}