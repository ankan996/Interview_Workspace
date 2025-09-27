package Java8_2;

import java.util.Arrays;
import java.util.List;

public class TestStringMorganStanley {
    public static void main(String[] args) {
        List<String> arrayList = Arrays.asList("Pavan", "RaviTeja", "Chiranjeevi", "Venkatesh", "Nagarjuna");
        System.out.println(arrayList);

        // return list of names length >= 9
        List<String> result1 = arrayList.stream().filter(
                s -> (s.length() >= 9)
        ).toList();
        System.out.println(result1);

        // convert all the objects to upper case
        List<String> toUpperCase = arrayList.stream().map(
                String::toUpperCase
        ).toList();
        System.out.println(toUpperCase);

        // convert all the objects to lower case
        List<String> toLowerCase = arrayList.stream().map(
                String::toLowerCase
        ).toList();
        System.out.println(toLowerCase);

        // get the count of objects where the count is >= 9
        long count = arrayList.stream().filter(
                s -> (s.length() >= 9)
        ).count();
        System.out.println(count);

        // print all elements present inside the arraylist object using forEach()
        // using lambda expression
        System.out.println("Printing elements of list using lambda expression ---");
        arrayList.forEach(
                s -> System.out.print(s)
        );
        // using method reference
        System.out.println("Printing elements of list using method reference ---");
        arrayList.forEach(System.out::println);

    }
}
