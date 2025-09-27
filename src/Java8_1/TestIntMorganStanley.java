package Java8_1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class TestIntMorganStanley {
    public static void main(String[] args) {
        List<Integer> arrayList = Arrays.asList(0, 10, 20, 5, 15, 25);
        System.out.println(arrayList);

        // find even numbers
        List<Integer> evenNumbers = arrayList.stream().filter(
                i -> (i % 2) == 0
        ).toList();
        System.out.println(evenNumbers);

        // find odd numbers
        List<Integer> oddNumbers = arrayList.stream().filter(
                i -> (i % 2) != 0
        ).toList();
        System.out.println(oddNumbers);

        // adding all the numbers
        int sum = arrayList.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        // multiplying all the numbers with ZERO
        int resultWithZero = arrayList.stream().reduce(1, (a,b) -> (a * b));
        System.out.println(resultWithZero);

        // multiplying all the numbers without ZERO
        int resultWithoutZero = arrayList.stream().filter(
                n -> (n != 0)
        ).reduce(1, (a,b) -> (a * b));
        System.out.println(resultWithoutZero);

        // Ascending Order sorting
        List<Integer> sortingASC = arrayList.stream().sorted(Comparator.naturalOrder()).toList();
        System.out.println(sortingASC);

        // Descending Order sorting
        List<Integer> sortingDESC = arrayList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(sortingDESC);

        // find min and max value from the arraylist object
        Integer minValue = arrayList.stream().min(Integer::compareTo).orElseThrow(
                () -> new RuntimeException("List is empty.")
        );
        System.out.println(minValue);

        Integer maxValue = arrayList.stream().max(Integer::compareTo).orElseThrow(
                () -> new RuntimeException("List is empty.")
        );
        System.out.println(maxValue);

        // use toArray() to transfer each objects present inside the arrayList to a new Integer array
        Integer[] array = arrayList.toArray(Integer[]::new);
        for (Integer i : array) {
            System.out.print(i + " ");
        }

    }
}
