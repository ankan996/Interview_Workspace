package RandomPractice;

import java.util.HashMap;
import java.util.Map;

public class TwoSums {
    public static void main(String[] args) {
        int[] numbers = {2,11,5,10,7,8}; // (2 + 7) = 9
        int target = 9;
        int[] result = twoSum(numbers, target);
        System.out.println(result[0] + ", " + result[1]);
    }
    public static int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        Map<Integer, Integer> mapObject = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!(mapObject.containsKey(target - nums[i]))) {
                mapObject.put(nums[i], i);
            } else {
                result[1]= i;
                result[0] = mapObject.get(target - nums[i]);
            }
        }
        return result;
    }
}
