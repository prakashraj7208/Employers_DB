package zoho;


import java.time.LocalDate;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class EmployeeService {
    private final Map<Integer, Employee> db = new HashMap<>();

    public EmployeeService() {
        add(new Employee(1, "Sriram", 45, "Management", "CEO", "--",
                200000, "sriram@company.com", LocalDate.of(2010, 1, 1)));
        add(new Employee(2, "Mukund", 42, "HR", "HR Manager", "Sriram",
                120000, "mukund@company.com", LocalDate.of(2012, 3, 5)));
        add(new Employee(3, "Sebastian", 48, "Finance", "Finance Manager", "Sriram",
                150000, "sebastian@company.com", LocalDate.of(2009, 7, 15)));
        add(new Employee(4, "Aashritha", 42, "Product Management", "Dev Manager", "Sriram",
                130000, "aashritha@company.com", LocalDate.of(2011, 5, 20)));
        add(new Employee(5, "Mohammed Rafi", 35, "HR", "HR Lead", "Mukund",
                90000, "rafi@company.com", LocalDate.of(2015, 9, 12)));
    }

    public void add(Employee emp) { db.put(emp.getId(), emp); }
    public boolean remove(int id) { return db.remove(id) != null; }
    public Employee getById(int id) { return db.get(id); }
    public boolean exists(int id) { return db.containsKey(id); }
    public boolean isValidName(String name) {
        return db.values().stream().anyMatch(e -> e.getName().equalsIgnoreCase(name));
    }

    public List<Employee> search(Predicate<Employee> condition) {
        return db.values().stream().filter(condition).collect(Collectors.toList());
    }
    public double averageAge() {
        return db.values().stream().mapToInt(Employee::getAge).average().orElse(0);
    }

    public Optional<Employee> oldestEmployee() {
        return db.values().stream().max(Comparator.comparingInt(Employee::getAge));
    }

    public Optional<Employee> youngestEmployee() {
        return db.values().stream().min(Comparator.comparingInt(Employee::getAge));
    }

    public Map<String, Long> countPerDepartment() {
        return db.values().stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
    }
}
