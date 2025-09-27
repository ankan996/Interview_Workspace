package Java8_1;

import java.util.Comparator;
import java.util.List;

public class TestIntPractice {
    public static void main(String[] args) {
        List<Integer> arrayList = List.of(0, 10, 20, 5, 15, 25);

        // find even numbers

        List<Integer> evenNums = arrayList.stream().filter(integer -> (integer % 2) == 0).toList();
        System.out.println("Even numbers - " + evenNums);

        // adding all the numbers

        int sum = arrayList.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Adding all numbers - " + sum);

        // multiplying all the numbers with ZERO

        int productWithZero = arrayList.stream().reduce(
                1, (a,b) -> (a * b)
        );

        System.out.println("Product with zero - " + productWithZero);

        // multiplying all the numbers without ZERO

        int productWithoutZero = arrayList.stream().filter(n -> n!= 0)
                .reduce(1, (a,b) -> (a*b));
        System.out.println("Product without zero - " + productWithoutZero);

        // Ascending Order sorting

        List<Integer> ascSort = arrayList.stream().sorted().toList();
        System.out.println("Ascending Order - " + ascSort);

        // Descending Order sorting

        List<Integer> descSort = arrayList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println("Descending Order - " + descSort);

        // find min and max value from the arraylist object

        Integer minValue = arrayList.stream().min(Integer::compareTo).get();
        System.out.println("Minimum value - " + minValue);

        Integer maxValue = arrayList.stream().max(Integer::compareTo).get();
        System.out.println("Maximum value - " + maxValue);

        // use toArray() to transfer each objects present inside the arrayList to a new Integer array

        Integer[] array = arrayList.toArray(Integer[]::new);

        // iterate the elements present inside the array and print the elements one by one
        System.out.println("Printing the array - ");
        for (Integer integer : array) {
            System.out.print(integer + " ");
        }
    }
}
