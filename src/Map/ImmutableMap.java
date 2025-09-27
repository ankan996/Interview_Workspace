package Map;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMap {
    public static void main(String[] args) {
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("A", 1);
        map1.put("B", 2);
        Map<String, Integer> map2 = Collections.unmodifiableMap(map1);
        System.out.println(map2);
        map1.put("C", 3); // violation of immutability
        System.out.println(map2);

        // Map.of() & Map.ofEntries() are immutable maps

        // java 9 - Map.of() - upto 10 entries.

        Map<String, Integer> map3 = Map.of(
                "Shubham", 98,
                "Vivek", 99,
                "Ankan", 95,
                "Rohit", 92,
                "Priya", 97,
                "Neha", 93,
                "Amit", 96,
                "Karan", 94,
                "Simran", 91,
                "Rahul", 90
        );
        System.out.println("Line no 22 - " + map3);

        // for more than 10 entries - Map.ofEntries()

        Map<String, Integer> map4 = Map.ofEntries(
                Map.entry("Shubham", 98),
                Map.entry("Vivek", 99),
                Map.entry("Ankan", 95),
                Map.entry("Rohit", 92),
                Map.entry("Priya", 97),
                Map.entry("Neha", 93),
                Map.entry("Amit", 96),
                Map.entry("Karan", 94),
                Map.entry("Simran", 91),
                Map.entry("Rahul", 90),
                Map.entry("Meena", 89)
        );
        System.out.println("Line no 30 - " + map4);

    }
}
