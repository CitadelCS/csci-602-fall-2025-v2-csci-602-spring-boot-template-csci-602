package edu.citadel.hw1;

import java.time.LocalDate;
import java.util.Objects;

public class SalariedEmployee extends Employee {
    private double annualSalary;


    //Constructor
    public SalariedEmployee(String name, LocalDate hireDate, double annualSalary) {
        super(name, hireDate);
        this.annualSalary = annualSalary;
    }


    //Getter
    public double getAnnualSalary() {
        return annualSalary;
    }


    @Override
    public double getMonthlyPay(){
        return annualSalary / 12.0;
    }


    @Override
    public String toString(){
        return String.format("HourlyEmployee[name=%s, hireDate=%s, annualSalary=%.1f]", getName(), getHireDate(), getAnnualSalary());
    }
    

    @Override
    public int hashCode(){
        return Objects.hash(getName(), getHireDate(), getAnnualSalary());
    }


    @Override
    public boolean equals(Object obj){
        if (this == obj){   //Check if references are equal
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()){  //Check that obj type
            return false;
        }

        SalariedEmployee other = (SalariedEmployee) obj;

        return getName().equals(other.getName()) && 
                getHireDate().equals(other.getHireDate()) && 
                Double.compare(annualSalary, other.annualSalary) == 0;

    }
}
