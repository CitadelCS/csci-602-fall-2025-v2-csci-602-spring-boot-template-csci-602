import java.time.LocalDate;

public class SalariedEmployee extends Employee {
    private String name;
    private LocalDate hireDate;
    private double annualSalary;

    public SalariedEmployee(String name, LocalDate hireDate, double annualSalary) {
        super(name, hireDate);
        this.annualSalary = annualSalary;
    }
    public double getAnnualSalary() {
        return annualSalary;
    }

    @Override
    public double getMonthlyPay() {
        return annualSalary / 12.0;
    }

    public String toString() {
        return String.format("SalariedEmployee[name=%s, hireDate=%s, annualSalary=%.1f",
                getName(), getHireDate(), annualSalary);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
