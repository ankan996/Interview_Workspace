package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class IntermediateOps {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Akshit", "Ram", "Shyam", "Ghanshyam", "Akshit");
        long result = list.stream().filter(s -> s.startsWith("A")).count();
        System.out.println(result);

        List<String> upperCase = list.stream().map(String::toUpperCase).toList();
        System.out.println(upperCase);

        List<String> sortedList = list.stream().sorted().toList();
        System.out.println(sortedList);

        List<String> sortedListByLengthASC = list.stream().sorted(Comparator.comparingInt(String::length)).toList();
        System.out.println(sortedListByLengthASC);

        List<String> sortedListByLengthDESC = list.stream().sorted(Comparator.comparingInt(String::length).reversed()).toList();
        System.out.println(sortedListByLengthDESC);

        // distinct
        System.out.println(list.stream().filter(x -> x.startsWith("A")).distinct().count());
    }
}
