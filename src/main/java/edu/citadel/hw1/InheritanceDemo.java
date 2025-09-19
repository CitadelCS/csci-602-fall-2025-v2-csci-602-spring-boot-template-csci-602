package edu.citadel.hw1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class InheritanceDemo {
    
    public static void main(String[] args){
        
        //Initialize the Employee ArrayList
        ArrayList<Employee> employees = new ArrayList<>();


        //Create and add hourly employees
        employees.add(new HourlyEmployee("John Doe", LocalDate.of(2009, 5, 21), 50.5, 160.0));
        employees.add(new HourlyEmployee("Jane Doe", LocalDate.of(2005, 9, 1), 150.5, 80.0));

        //Create and add salaried employees
        employees.add(new SalariedEmployee("Moe Howard", LocalDate.of(2004, 1, 1), 75000.0));
        employees.add(new SalariedEmployee("Curly Howard", LocalDate.of(2018, 1, 1), 105000.0));


        //Print out list of unsorted employees
        System.out.println("List of Employees (before sorting):");
        for (Employee i : employees){
            System.out.println(i);
        }

        System.out.println();


        //Sort employee list using Collections
        Collections.sort(employees);


        //Print sorted list of employees
        System.out.println("List of Employees (after sorting):");
        for (Employee i : employees){
            System.out.println(i);
        }

        System.out.println();


        //Print list of montly pay for employees
        System.out.println("Monthly Pay:");
        double totalPay = 0;
        for (Employee i : employees){
            System.out.printf("%s: $%,.2f\n", i.getName(), i.getMonthlyPay());

            //Calculate total monthly pay
            totalPay += i.getMonthlyPay();
        }

        //Print total montly pay
        System.out.printf("Total Monthly Pay: $%,.2f", totalPay);


    }

}
