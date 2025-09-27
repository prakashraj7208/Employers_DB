package zoho;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private final EmployeeService service;
    private final Scanner sc = new Scanner(System.in);
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final String ADMIN_USER = "admin";
    private final String ADMIN_PASS = "password";

    public ConsoleUI(EmployeeService service) { this.service = service; }

    public void start() {
        if (!login()) return;

        boolean run = true;
        while (run) {
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Show All Records");
            System.out.println("2. Search & Filters");
            System.out.println("3. Add Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Remove Employee");
            System.out.println("6. Statistics");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1: showAll(); break;
                case 2: searchMenu(); break;
                case 3: addEmployee(); break;
                case 4: updateEmployee(); break;
                case 5: removeEmployee(); break;
                case 6: showStatistics(); break;
                case 7: run = false; break;
                default: System.out.println("❌ Invalid choice!");
            }
        }
    }

    private boolean login() {
        System.out.println("===== Admin Login =====");
        System.out.print("Username: "); String user = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();

        if (ADMIN_USER.equals(user) && ADMIN_PASS.equals(pass)) {
            System.out.println("✅ Login successful!");
            return true;
        } else {
            System.out.println("❌ Invalid credentials. Exiting...");
            return false;
        }
    }

    private void printHeader() { System.out.println(Employee.getHeader()); }

    private void showAll() {
        List<Employee> employees = service.search(e -> true);
        if (employees.isEmpty()) System.out.println("⚠ No employees found!");
        else {
            printHeader();
            for (Employee e : employees) System.out.println(e);
        }
    }

    private void addEmployee() {
        System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
        if (service.exists(id)) { System.out.println("❌ ID already exists!"); return; }

        System.out.print("Enter Name: "); String name = sc.nextLine();
        System.out.print("Enter Age: "); int age = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Department: "); String dept = sc.nextLine();
        System.out.print("Enter Designation: "); String des = sc.nextLine();
        System.out.print("Enter Reporting To: "); String rep = sc.nextLine();
        System.out.print("Enter Salary: "); double salary = sc.nextDouble(); sc.nextLine();
        System.out.print("Enter Email: "); String email = sc.nextLine();
        System.out.print("Enter Joining Date (yyyy-MM-dd): ");
        LocalDate jd = LocalDate.parse(sc.nextLine(), formatter);

        service.add(new Employee(id, name, age, dept, des, rep, salary, email, jd));
        System.out.println("✅ Employee added successfully!");
    }

    private void updateEmployee() {
        System.out.print("Enter Employee ID to update: "); int id = sc.nextInt(); sc.nextLine();
        Employee emp = service.getById(id);
        if (emp == null) { System.out.println("❌ Invalid ID!"); return; }

        boolean run = true;
        while (run) {
            System.out.println("\nUpdate Fields for " + emp.getName());
            System.out.println("1. Name  2. Age  3. Department  4. Designation  5. Reporting To");
            System.out.println("6. Salary  7. Email  8. Joining Date  9. Exit");
            System.out.print("Choice: "); int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1: System.out.print("New Name: "); emp.setName(sc.nextLine()); break;
                case 2: System.out.print("New Age: "); emp.setAge(sc.nextInt()); sc.nextLine(); break;
                case 3: System.out.print("New Department: "); emp.setDepartment(sc.nextLine()); break;
                case 4: System.out.print("New Designation: "); emp.setDesignation(sc.nextLine()); break;
                case 5: System.out.print("New Reporting To: "); emp.setReportingTo(sc.nextLine()); break;
                case 6: System.out.print("New Salary: "); emp.setSalary(sc.nextDouble()); sc.nextLine(); break;
                case 7: System.out.print("New Email: "); emp.setEmail(sc.nextLine()); break;
                case 8: System.out.print("New Joining Date (yyyy-MM-dd): "); emp.setJoiningDate(LocalDate.parse(sc.nextLine(), formatter)); break;
                case 9: run = false; break;
                default: System.out.println("❌ Invalid choice!"); break;
            }
        }
    }

    private void removeEmployee() {
        System.out.print("Enter ID to remove: ");
        int id = sc.nextInt(); sc.nextLine();

        Employee emp = service.getById(id);
        if (emp == null) {
            System.out.println("❌ Invalid ID!");
            return;
        }

        // Find all employees reporting to this person
        List<Employee> subordinates = service.search(e -> e.getReportingTo().equalsIgnoreCase(emp.getName()));
        for (Employee sub : subordinates) {
            System.out.print(sub.getName() + " reports to " + emp.getName() + ". Enter replacement: ");
            String replacement = sc.nextLine();

            while (!service.isValidName(replacement)) {
                System.out.print("❌ Invalid replacement. Enter a valid employee name: ");
                replacement = sc.nextLine();
            }

            sub.setReportingTo(replacement);
        }

        // Now remove the employee
        service.remove(id);
        System.out.println("✅ Employee removed successfully!");
    }


    private void searchMenu() {
        System.out.println("\n===== Search Menu =====");
        System.out.println("1. By Name  2. By Department  3. By Designation");
        System.out.println("4. Age >=  5. Age <=  6. Name Contains");
        System.out.print("Enter choice: "); int ch = sc.nextInt(); sc.nextLine();

        List<Employee> results = null;
        switch (ch) {
            case 1: System.out.print("Enter Name: "); String name = sc.nextLine();
                results = service.search(e -> e.getName().equalsIgnoreCase(name)); break;
            case 2: System.out.print("Enter Department: "); String dept = sc.nextLine();
                results = service.search(e -> e.getDepartment().equalsIgnoreCase(dept)); break;
            case 3: System.out.print("Enter Designation: "); String des = sc.nextLine();
                results = service.search(e -> e.getDesignation().equalsIgnoreCase(des)); break;
            case 4: System.out.print("Enter Age: "); int a1 = sc.nextInt(); results = service.search(e -> e.getAge() >= a1); break;
            case 5: System.out.print("Enter Age: "); int a2 = sc.nextInt(); results = service.search(e -> e.getAge() <= a2); break;
            case 6: System.out.print("Enter substring: "); String sub = sc.nextLine();
                results = service.search(e -> e.getName().toLowerCase().contains(sub.toLowerCase())); break;
            default: System.out.println("❌ Invalid choice!"); return;
        }

        if (results == null || results.isEmpty()) System.out.println("⚠ No matching records!");
        else { printHeader(); for (Employee e : results) System.out.println(e); }
    }

    private void showStatistics() {
        System.out.println("\n===== Statistics =====");
        System.out.printf("Average Age: %.2f\n", service.averageAge());

        service.oldestEmployee().ifPresent(e -> System.out.println("Oldest Employee: " + e.getName() + " (" + e.getAge() + ")"));
        service.youngestEmployee().ifPresent(e -> System.out.println("Youngest Employee: " + e.getName() + " (" + e.getAge() + ")"));

        System.out.println("Employees per Department:");
        Map<String, Long> countDept = service.countPerDepartment();
        for (Map.Entry<String, Long> entry : countDept.entrySet())
            System.out.println(entry.getKey() + ": " + entry.getValue());
    }
}
