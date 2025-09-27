package Java8_2;

import java.util.ArrayList;
import java.util.List;

public class TestStringJPMC {
    public static void main(String[] args) {
        List<String> arrayList = new ArrayList<>();

        arrayList.add("Pavan");
        arrayList.add("RaviTeja");
        arrayList.add("Chiranjeevi");
        arrayList.add("Venkatesh");
        arrayList.add("Nagarjuna");

        System.out.println(arrayList);

        // return list of names length >= 9
        List<String> result = arrayList.stream().filter(s -> s.length() >= 9).toList();
        System.out.println(result);
        // convert all the objects to upper case
        List<String> result1 = arrayList.stream().map(String::toUpperCase).toList();
        System.out.println(result1);
        // convert all the objects to lower case
        List<String> result2 = arrayList.stream().map(String::toLowerCase).toList();
        System.out.println(result2);
        // get the count of objects where the count is >= 9
        long count = arrayList.stream().filter(s -> s.length() >= 9).count();
        System.out.println(count);
        // print all elements present inside the arraylist object using forEach()

        // using lambda expression
        System.out.println("Printing elements of list using lambda expression ---");
        arrayList.forEach(s -> System.out.println(s));

        // using method reference
        System.out.println("Printing elements of list using method reference ---");
        arrayList.forEach(System.out::println);

    }
}