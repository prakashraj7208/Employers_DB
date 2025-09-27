package zoho;
import zoho.EmployeeService;
import zoho.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        ConsoleUI ui = new ConsoleUI(service);
        ui.start();
    }
}
