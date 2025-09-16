import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class InheritanceDemo {

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        HourlyEmployee hourlyEmployee = new HourlyEmployee("John Doe",
                LocalDate.of(2009,5,21), 50.5, 160.0);
        HourlyEmployee secondHourlyEmployee = new HourlyEmployee("John Doe",
                LocalDate.of(2005,9,21), 150.5, 90.0);
        employees.add(hourlyEmployee);
        employees.add(secondHourlyEmployee);

        SalariedEmployee salariedEmployee = new SalariedEmployee("Moe Howard",
                LocalDate.of(2004, 01, 01), 75000.0);
        SalariedEmployee secondSalariedEmployee = new SalariedEmployee("Curly Howard",
                LocalDate.of(2018, 01, 01), 105000.0);
        employees.add(salariedEmployee);
        employees.add(secondSalariedEmployee);

        System.out.println("List of Employees (before sorting)");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        System.out.println();

        System.out.println("List of Employees (after sorting)");
        Collections.sort(employees);
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        System.out.println();

        System.out.println("Monthly Pay");
        for (Employee employee : employees) {
            System.out.println(employee.getMonthlyPay());
        }
    }
}
