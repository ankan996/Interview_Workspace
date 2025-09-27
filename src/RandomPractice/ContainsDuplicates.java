package RandomPractice;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 3};
        boolean result = checkDuplicates(arr);
        System.out.println(result);
    }

    public static boolean checkDuplicates(int[] arr) {
        Set<Integer> result = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (result.contains(arr[i])) {
                return true;
            } else {
                result.add(arr[i]);
            }
        }
        return false;
    }

}

