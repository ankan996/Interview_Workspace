package Visa_Java_8;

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



        // Ascending order Sorting based on Employee Number




        // Descending order Sorting based on Employee Number



        // Ascending order Sorting based on Employee Name



        // Descending order Sorting based on Employee Name



    }
}
