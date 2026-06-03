package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

public class App {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc= new Scanner(System.in);
        Employee employee = new Employee();

        System.out.println("Type the employee info: ");
        System.out.print("Name: ");
        employee.name = sc.nextLine();
        System.out.print("Gross Salary: ");
        employee.grossSalary= sc.nextDouble();
        System.out.print("Tax: ");
        employee.tax = sc.nextDouble();

        System.out.println("Nome: "+employee);

        System.out.println("Which percentage ot increase salary? ");
        employee.increaseSalary(sc.nextDouble());

        System.out.println("Nome: "+employee);

        sc.close();
    }
}
