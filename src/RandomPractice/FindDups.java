package RandomPractice;

import java.util.ArrayList;
import java.util.List;

public class FindDups {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 7, 8, 2, 3, 1};
        List<Integer> result = findDuplicates(arr);
        System.out.println(result);
    }

    public static List<Integer> findDuplicates(int[] arr) {
        // edge case check
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Invalid input !!!");
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            int index = Math.abs(arr[i]);
            if (arr[index - 1] < 0) {
                result.add(Math.abs(arr[i]));
            } else {
                arr[index - 1] = -1 * arr[index - 1];
            }
        }
        return result;
    }
}
