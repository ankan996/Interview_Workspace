package Java8_1;

import java.util.Comparator;
import java.util.List;

public class TestIntJPMC {
    public static void main(String[] args) {
        List<Integer> arrayList = List.of(0, 10, 20, 5, 15, 25);

        // find even numbers
        List<Integer> evenNumbers = arrayList.stream().filter(i -> (i % 2) == 0).toList();
        System.out.println(evenNumbers);
        // adding all the numbers
        int resultOfSum = arrayList.stream().mapToInt(Integer::intValue).sum();
        System.out.println(resultOfSum);
        // multiplying all the numbers with ZERO
        int resultOfProdWith0 = arrayList.stream().reduce(1, (a, b) -> (a * b));
        System.out.println(resultOfProdWith0);
        // multiplying all the numbers without ZERO
        int resultOfProdWithout0 =arrayList.stream().filter(n -> n != 0).reduce(
                1, (a, b) -> (a * b)
        );
        System.out.println(resultOfProdWithout0);
        // Ascending Order sorting
        List<Integer> sortASC = arrayList.stream().sorted().toList();
        System.out.println(sortASC);
        // Descending Order sorting
        List<Integer> sortDESC = arrayList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(sortDESC);
        // find min and max value from the arraylist object
        Integer minValue = arrayList.stream().min(Integer::compareTo).get();
        System.out.println(minValue);
        Integer maxValue = arrayList.stream().max(Integer::compareTo).get();
        System.out.println(maxValue);
        // use toArray() to transfer each objects present inside the arrayList to a new Integer array
        Integer[] array = arrayList.toArray(Integer[]::new);
        for (Integer arr : array) {
            System.out.print(arr + " ");
        }
        System.out.println();
    }
}
