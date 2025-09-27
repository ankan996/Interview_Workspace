package Java8_4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestListJPMC {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();

        arrayList.add(0);
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(5);
        arrayList.add(15);
        arrayList.add(25);

        System.out.println("Descending order sorting ...");
        arrayList.sort(new MyComparator());
        System.out.println(arrayList);

        System.out.println("Using ternary operator ...");
        arrayList.sort((i1, i2) -> (i1 < i2) ? +1 : (i1 > i2) ? -1 : 0);
        System.out.println(arrayList);

        System.out.println("Using lambda expression ...");
        arrayList.sort((i1, i2) -> -(i1.compareTo(i2)));
        System.out.println(arrayList);

        System.out.println("Using advanced lambda expression ...");
        arrayList.sort(Comparator.naturalOrder());
        System.out.println("DNSO - " + arrayList);

        arrayList.sort(Comparator.reverseOrder());
        System.out.println(arrayList);


    }
}
