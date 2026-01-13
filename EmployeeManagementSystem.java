import java.io.*;
import java.util.*;

class Employee {
    private String id;
    private String name;
    private String department;
    private double salary;

    public Employee(String id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return id + "," + name + "," + department + "," + salary;
    }
}

class EmployeeManager {
    private Map<String, Employee> employees = new HashMap<>();
    private static final String FILE_NAME = "employees.txt";

    public EmployeeManager() {
        loadFromFile();
    }

    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    employees.put(data[0], new Employee(data[0], data[1], data[2], Double.parseDouble(data[3])));
                }
            }
        } catch (IOException e) {
            System.out.println("No existing file found, starting fresh.");
        }
    }

    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees.values()) {
                bw.write(emp.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void addEmployee(String id, String name, String dept, double salary) {
        if (employees.containsKey(id)) {
            System.out.println("Employee ID must be unique!");
            return;
        }
        if (salary <= 0) {
            System.out.println("Salary must be positive!");
            return;
        }
        if (dept == null || dept.isEmpty()) {
            System.out.println("Department cannot be empty!");
            return;
        }
        employees.put(id, new Employee(id, name, dept, salary));
        saveToFile();
        System.out.println("Employee added successfully.");
    }

    public void displayAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Employee emp : employees.values()) {
            System.out.println(emp);
        }
    }

    public void searchById(String id) {
        Employee emp = employees.get(id);
        if (emp != null) {
            System.out.println("Found: " + emp);
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void updateSalary(String id, double newSalary) {
        Employee emp = employees.get(id);
        if (emp != null) {
            if (newSalary <= 0) {
                System.out.println("Salary must be positive!");
                return;
            }
            emp.setSalary(newSalary);
            saveToFile();
            System.out.println("Salary updated.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void deleteEmployee(String id) {
        if (employees.remove(id) != null) {
            saveToFile();
            System.out.println("Employee deleted.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void displaySorted() {
        List<Employee> list = new ArrayList<>(employees.values());
        list.sort(Comparator.comparingDouble(Employee::getSalary));
        for (Employee emp : list) {
            System.out.println(emp);
        }
    }

    public void displayDepartments() {
        Set<String> depts = new HashSet<>();
        for (Employee emp : employees.values()) {
            depts.add(emp.getDepartment());
        }
        System.out.println("Departments: " + depts);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Simple login system
        System.out.print("Enter username: ");
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        if (!user.equals("admin") || !pass.equals("1234")) {
            System.out.println("Login failed!");
            return;
        }

        EmployeeManager manager = new EmployeeManager();

        while (true) {
            System.out.println("\nEmployee Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Display Sorted Employees");
            System.out.println("7. Display Departments");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();
                    manager.addEmployee(id, name, dept, sal);
                    break;
                case 2:
                    manager.displayAll();
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    manager.searchById(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    String uid = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    double nsal = sc.nextDouble();
                    manager.updateSalary(uid, nsal);
                    break;
                case 5:
                    System.out.print("Enter ID: ");
                    manager.deleteEmployee(sc.nextLine());
                    break;
                case 6:
                    manager.displaySorted();
                    break;
                case 7:
                    manager.displayDepartments();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
