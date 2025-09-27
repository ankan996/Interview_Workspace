package Collections.Old;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(4);
        list.add(2);
        list.add(3);
        Integer[] array1 = list.toArray(new Integer[0]);

        for (int x : array1) {
            System.out.println(x);
        }



//        list.add(0,0);
//        List<Integer> list1 = List.of(4,5,6,7,8,9);
//        list.addAll(list1);
//
//        list.remove(Integer.valueOf(1));
//
//        System.out.println(list);
//
//        List<String> fruits = new ArrayList<>();
//
//        fruits.add("Apple");
//        fruits.add("Apple");
//        fruits.add("Banana");
//        fruits.add("Cherry");
//        fruits.add("Banana");
//        fruits.add("Date");
//        fruits.remove("Apple");
        //System.out.println(fruits);







    }
}
