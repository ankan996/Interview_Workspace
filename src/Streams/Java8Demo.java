package Streams;

import java.util.Locale;
import java.util.function.Predicate;

public class Java8Demo {
    public static void main(String[] args) {

        Thread t1 = new Thread(
                () -> System.out.println("Hello")
        );
        t1.start();

        Predicate<Integer> isEven = x -> (x % 2) == 0;
        boolean res = isEven.test(4);
        System.out.println(res);

        Predicate<String> isWordStartingWithA = s -> s.startsWith("A");
        boolean res1 = isWordStartingWithA.test("Ankan");
        System.out.println(res1);

        Predicate<String> isWordEndingWithA = s -> s.endsWith("A".toLowerCase(Locale.ROOT));
        boolean res2 = isWordEndingWithA.test("Ankita");
        System.out.println(res2);




    }
}


    /*class Task implements Runnable {
        @Override
        public void run() {
            System.out.println("Hello");
        }
    }*/
