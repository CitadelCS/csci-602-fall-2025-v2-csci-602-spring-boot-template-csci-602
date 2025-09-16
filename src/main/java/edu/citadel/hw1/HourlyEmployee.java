import java.time.LocalDate;
import java.util.Objects;

public class HourlyEmployee extends Employee {
    private String name;
    private LocalDate hireDate;
    private double wageRate;
    private double hoursWorked;

    public HourlyEmployee(String name, LocalDate hireDate, double wageRate, double hoursWorked) {
        super(name, hireDate);
        this.wageRate = wageRate;
        this.hoursWorked = hoursWorked;
    }

    public double getWageRate() {
        return wageRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double getMonthlyPay() {
        return hoursWorked * wageRate;
    }

    public String toString() {
        return String.format("HourlyEmployee[name=%s, hireDate=%s, wageRate=%.1f, hoursWorked=%.1f",
                getName(), getHireDate() , wageRate, hoursWorked);
    }

    public int hashCode() {
        return Objects.hash(name, hireDate);
    }

    public boolean equals(Object employee) {
       return super.equals(employee);
    }

}
