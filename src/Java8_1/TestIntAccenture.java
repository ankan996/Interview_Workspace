package Java8_1;

import java.util.Comparator;
import java.util.List;

public class TestIntAccenture {
    public static void main(String[] args) {
        List<Integer> list = List.of(0, 10, 20, 5, 15, 25);
        // find even numbers
        List<Integer> evenNumbers = list.stream().filter(i -> (i % 2) == 0).toList();
        System.out.println(evenNumbers);
        // adding all the numbers
        int resultOfSum = list.stream().mapToInt(Integer::intValue).sum();
        System.out.println(resultOfSum);
        // multiplying all the numbers with ZERO
        int productWith0 = list.stream().reduce(1, (a,b) -> (a*b));
        System.out.println(productWith0);
        // multiplying all the numbers without ZERO
        int productWithout0 = list.stream().filter(n -> (n != 0)).reduce(1, (a,b) -> (a * b));
        System.out.println(productWithout0);
        // Ascending Order sorting
        List<Integer> sortASC = list.stream().sorted(Comparator.naturalOrder()).toList();
        System.out.println(sortASC);
        // Descending Order sorting
        List<Integer> sortDESC = list.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(sortDESC);
        // find min and max value from the arraylist object
        int minValue = list.stream().min(Integer::compareTo).get();
        System.out.println(minValue);
        int maxValue = list.stream().max(Integer::compareTo).get();
        System.out.println(maxValue);
        // use toArray() to transfer each objects present inside the arrayList to a new Integer array
        Integer[] array = list.toArray(Integer[]::new);
        for (Integer arr : array) {
            System.out.print(arr + " ");
        }
        System.out.println();
    }
}
