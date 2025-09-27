package Collections.EngineeringDigest;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Akshit");
        map.put(2, "Neha");
        map.put(3, "Shubham");

        System.out.println(map);

        String student1 = map.get(3);
        System.out.println(student1);

        String student2 = map.get(69);
        System.out.println(student2);

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Shubham"));

        Set<Integer> keys = map.keySet();
        for (int i : keys) {
            System.out.println(map.get(i));
        }

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            entry.setValue(entry.getValue().toUpperCase());
        }
        System.out.println(map);

        //map.remove(3);
        boolean result = map.remove(2, "Ankan");
        System.out.println("Is removed: " + result);
        System.out.println(map);
    }
}