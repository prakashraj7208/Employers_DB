package zoho;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Employee {
    private int id;
    private String name;
    private int age;
    private String department;
    private String designation;
    private String reportingTo;
    private double salary;
    private String email;
    private LocalDate joiningDate;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Employee(int id, String name, int age, String department, String designation,
                    String reportingTo, double salary, String email, LocalDate joiningDate) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.designation = designation;
        this.reportingTo = reportingTo;
        this.salary = salary;
        this.email = email;
        this.joiningDate = joiningDate;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public String getReportingTo() { return reportingTo; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }
    public LocalDate getJoiningDate() { return joiningDate; }


    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDepartment(String department) { this.department = department; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setReportingTo(String reportingTo) { this.reportingTo = reportingTo; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setEmail(String email) { this.email = email; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }

    @Override
    public String toString() {
        return String.format("%-5d %-15s %-5d %-25s %-20s %-15s %-10.2f %-25s %-12s",
                id, name, age, department, designation, reportingTo, salary, email, joiningDate.format(formatter));
    }

    public static String getHeader() {
        return String.format("%-5s %-15s %-5s %-25s %-20s %-15s %-10s %-25s %-12s",
                "ID", "NAME", "AGE", "DEPARTMENT", "DESIGNATION", "REPORTING TO",
                "SALARY", "EMAIL", "JOIN DATE");
    }
}
