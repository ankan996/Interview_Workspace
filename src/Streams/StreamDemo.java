package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        List<Integer> evenNumbers = numbers.stream().filter(x -> (x % 2) == 0).toList();
        System.out.println(evenNumbers);
        System.out.println(numbers.stream().filter(x -> (x % 2) == 0).count());

        String[] array = {"a", "b", "c"};
        Stream<String> stream1 = Arrays.stream(array);


    }
}
