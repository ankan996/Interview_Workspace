package DSA;

import java.util.HashMap;
import java.util.Map;

public class KdiffPairs1 {
    public static void main(String[] args) {
        int[] nums1 = {3, 1, 4, 1, 5};
        int k1 = 2;
        System.out.println("Output: " + findPairs(nums1, k1));
    }

    public static int findPairs(int[] nums, int k) {
        Map<Integer, Integer> mapObject = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mapObject.put(nums[i], mapObject.getOrDefault(nums[i], 0) + 1);
        }
        int count = 0;
        for (Map.Entry<Integer, Integer> entry : mapObject.entrySet()) {
            // condition : where k = 0
            if (k == 0) {
                if (entry.getValue() >= 2) {
                    count++;
                }
            }

            if (mapObject.containsKey(k + entry.getKey())) {
                count++;
            }
        }
        return count;
    }

}
