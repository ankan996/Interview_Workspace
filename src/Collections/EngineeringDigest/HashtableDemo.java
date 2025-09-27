package Collections.EngineeringDigest;

import java.util.HashMap;
import java.util.Hashtable;

public class HashtableDemo {
    public static void main(String[] args) {
        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(1, "Apple");
        hashtable.put(2, "Banana");
        hashtable.put(3, "Cherry");
        System.out.println(hashtable);

        hashtable.remove(1);
        System.out.println(hashtable);

        //HashMap<Integer, String> map = new HashMap<>();
        Hashtable<Integer, String> map = new Hashtable<>();

        // First Thread
        Thread thread1 = new Thread(
                () -> {
                    for (int i = 0; i < 1000; i++) {
                        map.put(i, "Thread-1");
                    }
                }
        );

        // Second Thread
        Thread thread2 = new Thread(
                () -> {
                    for (int i = 1000; i < 2000; i++) {
                        map.put(i, "Thread-2");
                    }
                }
        );

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Final size of HashMap: " + map.size());

    }
}
