package Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(31, "Akshit");
        map.put(42, "Neha");
        map.put(53, "Shubham");
        System.out.println(map);

        String student = map.get(3);
        System.out.println(student);

        String s = map.get(69);
        System.out.println(s);

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Shubham"));

        // print set of keys - 1st approach
        System.out.println("First Approach");
        Set<Integer> keySet = map.keySet();
        for (int i : keySet) {
            System.out.print(i + " ");
        }
        System.out.println();

        // print set of keys - 1st approach
        System.out.println("Second Approach");
        for (int i : map.keySet()) {
            System.out.print(i + " ");
        }
        System.out.println();

        // print values
        System.out.println("Printing Values");
        for (int i : map.keySet()) {
            System.out.print(map.get(i) + " ");
        }
        System.out.println();

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // convert all the values inside the map to upper case
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            entry.setValue(entry.getValue().toUpperCase());
        }
        System.out.println(map);

        //map.remove(31);
        boolean result = map.remove(53, "Akshit");
        System.out.println(result);
        System.out.println(map);
    }
}