import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class EmployeePayrollService {

    private List<EmployeePayrollData> employeePayrollList;

    // Constructor
    public EmployeePayrollService(List<EmployeePayrollData> employeePayrollList) {
        this.employeePayrollList = employeePayrollList;
    }

    public static void main(String[] args) {

        List<EmployeePayrollData> employeePayrollList = new ArrayList<>();
        EmployeePayrollService employeePayrollService =
                new EmployeePayrollService(employeePayrollList);

        Scanner consoleInputReader = new Scanner(System.in);

        employeePayrollService.readEmployeePayrollData(consoleInputReader);
        employeePayrollService.writeEmployeePayrollData();

        consoleInputReader.close();
    }

    // Read data from console
    private void readEmployeePayrollData(Scanner consoleInputReader) {

        System.out.print("Enter Employee ID: ");
        int id = consoleInputReader.nextInt();

        consoleInputReader.nextLine(); // clear buffer

        System.out.print("Enter Employee Name: ");
        String name = consoleInputReader.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = consoleInputReader.nextDouble();

        employeePayrollList.add(new EmployeePayrollData(id, name, salary));
    }

    // Write data to console
    private void writeEmployeePayrollData() {
        System.out.println("\nWriting Employee Payroll to Console");
        employeePayrollList.forEach(System.out::println);
    }
}

