package RandomPractice;

import java.util.HashMap;
import java.util.Map;

public class KdiffPairs {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        int count = findPairs(nums, k);
        System.out.println(count);
    }

    public static int findPairs(int[] nums, int k) {
        // edge case check
        if (nums == null || nums.length == 0 || k < 0) {
            throw new IllegalArgumentException("Invalid input !!!");
        }
        Map<Integer, Integer> hashMap = new HashMap<>();
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            hashMap.put(nums[i], hashMap.getOrDefault(nums[i], 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : hashMap.entrySet()) {
            if (k == 0) {
                if (entry.getValue() >= 2) {
                    count++;
                }
            } else {
                // add K with every key present inside the hashMap
                // if key is present inside the hashMap after adding K then increment the count
                if (hashMap.containsKey(k + entry.getKey())) {
                    count++;
                }
            }
        }

        return count;
    }
}
