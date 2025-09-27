package Java8_5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainMS {
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee(200, "Deepika"));
        employeeList.add(new Employee(400, "Sunny"));
        employeeList.add(new Employee(300, "Mallika"));
        employeeList.add(new Employee(100, "Katrina"));

        // Printing the arraylist object by iterating
        employeeList.stream().forEach(
                employee -> System.out.println(
                        employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
                )
        );

        // Ascending order Sorting based on Employee Number
        System.out.println("ASC sort based on Employee Number");
        employeeList.stream().sorted(
                Comparator.comparingInt(Employee::getEmployeeNumber)
        ).forEach(
                employee -> System.out.println(
                        employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
                )
        );

        // Descending order Sorting based on Employee Number
        System.out.println("DESC sort based on Employee Number");
        employeeList.stream().sorted(
                Comparator.comparingInt(Employee::getEmployeeNumber).reversed()
        ).forEach(employee -> System.out.println(
           employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
        ));

        // Ascending order Sorting based on Employee Name
        System.out.println("ASC sort based on Employee Name");
        employeeList.stream().sorted(
                Comparator.comparing(Employee::getEmployeeName)
        ).forEach(
                employee -> System.out.println(
                        employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
                )
        );

        // Descending order Sorting based on Employee Name
        System.out.println("DESC sort based on Employee Name");
        employeeList.stream().sorted(
                Comparator.comparing(Employee::getEmployeeName).reversed()
        ).forEach(
                employee -> System.out.println(
                        employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
                )
        );

        // Ascending order Sorting based on Employee Name length
        System.out.println("ASC sort based on Employee Name length");
        employeeList.stream().sorted(
                Comparator.comparingInt((Employee employee) -> employee.getEmployeeName().length())
        ).forEach(
                employee -> System.out.println(
                        employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
                )
        );

        // Descending order Sorting based on Employee Name length
        System.out.println("DESC sort based on Employee Name length");
        employeeList.stream().sorted(
                Comparator.comparingInt((Employee employee) -> employee.getEmployeeName().length()).reversed()
        ).forEach(employee -> System.out.println(
                employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
        ));

        // Ascending order Sorting based on Employee Name length (then by alphabetical order)
        System.out.println("ASC sort based on Employee Name length + alphabetical");
        employeeList.stream().sorted(
                Comparator.comparingInt(
                        (Employee employee) -> employee.getEmployeeName().length()
                ).thenComparing(
                        Employee::getEmployeeName
                )
        ).forEach(
                employee -> System.out.println(
                        employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
                )
        );

        // Descending order Sorting based on Employee Name length (then by alphabetical order)
        System.out.println("DESC sort based on Employee Name length + alphabetical");
        employeeList.stream().sorted(
                Comparator.comparingInt(
                        (Employee employee) -> employee.getEmployeeName().length()
                ).reversed().thenComparing(Employee::getEmployeeName)
        ).forEach(
                (employee) -> System.out.println(
                        employee.getEmployeeName() + " - " + employee.getEmployeeNumber()
                )
        );

    }
}
