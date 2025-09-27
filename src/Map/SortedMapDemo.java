package Map;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {
    public static void main(String[] args) {
        SortedMap<String, Integer> map = new TreeMap<>(Comparator.comparing(String::length).reversed().thenComparing(Comparator.reverseOrder()));
        map.put("Vivek", 91);
        map.put("Shubham", 99);
        map.put("Mohit", 78);
        map.put("Vipul", 77);

        System.out.println(map);
        //{Shubham=99, Vivek=91, Vipul=77, Mohit=78}
        //{Shubham=99, Vivek=91, Vipul=77, Mohit=78}


        /*System.out.println(map.firstKey());
        System.out.println(map.lastKey());
        System.out.println(map.headMap(91));
        System.out.println(map.tailMap(91));*/

        //System.out.println(map.subMap(77, 91));
    }
}
