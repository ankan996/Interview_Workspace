package Java8_1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestInt {
    public static void main(String[] args) {
        List<Integer> arrayList = List.of(0, 10, 20, 5, 15, 25);

        // find even numbers

        List<Integer> evenNumber = arrayList.stream().filter(i -> (i % 2) == 0).toList();
        evenNumber.forEach(System.out::println);

        // adding all the numbers

        int sum = arrayList.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Adding all numbers inside the list - " + sum);

        // multiplying all the numbers with ZERO

        int productWithZero = arrayList.stream().reduce(
                1, (a, b) -> (a * b)
        );

        System.out.println("productWithZero - " + productWithZero);

        // multiplying all the numbers without ZERO

        int productWithoutZero = arrayList.stream().filter(n -> n != 0)
                .reduce(1, (a, b) -> (a * b));

        System.out.println("productWithoutZero - " + productWithoutZero);

        System.out.println("Ascending order sorting ---");

        List<Integer> ascSort = arrayList.stream().sorted().toList();
        ascSort.forEach(System.out::println);

        System.out.println("Descending order sorting ---");

        List<Integer> descSort = arrayList.stream().sorted(Comparator.reverseOrder()).toList();
        descSort.forEach(System.out::println);

        // find min and max value from the arraylist object

        Integer minValue = arrayList.stream().min(Integer::compareTo).get();
        System.out.println("Minimum value inside arraylist - " + minValue);

        Integer maxValue = arrayList.stream().max(Integer::compareTo).get();
        System.out.println("Maximum value inside arraylist - " + maxValue);

        // use toArray() to transfer each objects present inside the arrayList to a new Integer array

        Integer[] array = arrayList.toArray(Integer[]::new);

        // iterate the elements present inside the array and print the elements one by one

        for (Integer integer : array) {
            System.out.println(integer);
        }


    }
}
