package Java8_4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class TestListMS {
    public static void main(String[] args) {
        List<Integer> arrayList = Arrays.asList(0, 10, 20, 5, 15, 25);

        // desc sorting with MyComparatorDESC class
        arrayList.sort(new MyComparatorDESC());
        System.out.println(arrayList);

        // desc sorting using ternary operator
        arrayList.sort(
                (i1, i2) -> ((i1 < i2) ? +1 : (i1 > i2) ? -1 : 0)
        );
        System.out.println(arrayList);

        // desc sorting using lambda expression
        List<Integer> sortDESC = arrayList.stream().sorted(
                (i1, i2) -> (i2.compareTo(i1))
        ).toList();
        System.out.println(sortDESC);

        // desc sorting using advanced lambda expression
        List<Integer> sortAdvancedDESC = arrayList.stream().sorted(
                Comparator.reverseOrder()
        ).toList();
        System.out.println(sortAdvancedDESC);
    }
}
