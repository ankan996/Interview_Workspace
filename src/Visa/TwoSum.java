package Visa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {3,1};
        int target = 6;
        System.out.println(Arrays.toString(twoSum(nums, target)));
    }
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mapObj = new HashMap<>();
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (!(mapObj.containsKey(target - nums[i]))) {
                mapObj.put(nums[i], i);
            } else {
                result[1] = i;
                result[0] = mapObj.get(target - nums[i]);
            }
        }
        return result;
    }
}
