package DSA;

import java.util.HashMap;
import java.util.Map;

public class KdiffPairs {
    public static void main(String[] args) {
        int[] nums1 = {3, 1, 4, 1, 5};
        int k1 = 2;
        System.out.println("Output: " + findPairs(nums1, k1));
    }

    public static int findPairs(int[] nums, int k) {
        Map<Integer, Integer> objectMap = new HashMap<>();

        // insert all the elements inside the hashmap along with their frequency
        for (int i = 0; i < nums.length; i++) {
            objectMap.put(nums[i], objectMap.getOrDefault(nums[i], 0) + 1);
        }

        int count = 0;

        for (Map.Entry<Integer, Integer> entry : objectMap.entrySet()) {
            if (k == 0) { // condition : where k = 0
                if (entry.getValue() >= 2) {
                    count++;
                }
            }
            // add K with every keys present inside the hashmap
            // check if that key is present, if yes, then increment the counter
            if (objectMap.containsKey(k + entry.getKey())) {
                count++;
            }
        }
        return count;
    }
}
