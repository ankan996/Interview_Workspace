package DSA;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,4};
        boolean result = containsDuplicate(nums);
        System.out.println(result);
    }

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> object = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (object.contains(nums[i])) {
                return true;
            } else {
                object.add(nums[i]);

            }        }
        return false;
    }
}
