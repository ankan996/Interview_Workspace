package DSA;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] result = twoSum(nums, target);
        for (int i = 0; i < result.length; i++) {
            System.out.println(i);
        }

    }

    public static int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        Map<Integer, Integer> objectMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!(objectMap.containsKey(target - nums[i]))) {
                objectMap.put(nums[i], i);
            } else {
                result[1] = i;
                result[0] = objectMap.get(target - nums[i]);
            }
        }
        return result;
    }
}
