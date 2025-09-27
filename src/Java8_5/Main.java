package Java8_5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(200, "Deepika"));
        employeeList.add(new Employee(400, "Sunny"));
        employeeList.add(new Employee(300, "Mallika"));
        employeeList.add(new Employee(100, "Katrina"));

        // Printing the arraylist object by iterating

        System.out.println("Printing the arraylist object by iterating");
        employeeList.forEach(employee -> System.out.println(employee.getEmployeeNumber() + " | " +  employee.getEmployeeName()));

        // Ascending order Sorting based on Employee Number

        System.out.println("Ascending order Sorting based on Employee Number");
        employeeList.stream().sorted(Comparator.comparingInt(Employee::getEmployeeNumber)).forEach(employee -> System.out.println(
                employee.getEmployeeNumber() + " | " + employee.getEmployeeName()
        ));


        // Descending order Sorting based on Employee Number

        System.out.println("Descending order Sorting based on Employee Number");
        employeeList.stream().sorted(
                Comparator.comparingInt(Employee::getEmployeeNumber).reversed()).forEach(employee -> System.out.println(
                        employee.getEmployeeNumber() + " | " +  employee.getEmployeeName()));

        // Ascending order Sorting based on Employee Name

        System.out.println("Ascending order Sorting based on Employee Name");
        employeeList.stream().sorted(Comparator.comparing(Employee::getEmployeeName)).forEach(System.out::println);

        // Descending order Sorting based on Employee Name

        System.out.println("Descending order Sorting based on Employee Name");
        employeeList.stream().sorted(Comparator.comparing(Employee::getEmployeeName).reversed()).forEach(System.out::println);

    }
}
