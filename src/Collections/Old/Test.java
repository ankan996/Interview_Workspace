package Collections.Old;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(1);
        list.add(3);

        list.sort(Comparator.reverseOrder());
        System.out.println(list);

        List<String> words = Arrays.asList("banana", "apple", "date");
        words.sort((a,b) -> b.length() - a.length());
        System.out.println(words);
    }
}
