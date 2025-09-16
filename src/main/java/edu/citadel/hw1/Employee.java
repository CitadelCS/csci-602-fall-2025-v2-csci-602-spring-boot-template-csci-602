import java.time.LocalDate;
import java.util.Comparator;

public abstract class Employee implements Comparable<Employee> {
    private String name;
    private LocalDate hireDate;

    public Employee(String name, LocalDate hireDate) {
        this.name = name;
        this.hireDate = hireDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public abstract double getMonthlyPay();

    public int compareTo(Employee employee) {
        return (int) (getMonthlyPay() - employee.getMonthlyPay());
    }
}
