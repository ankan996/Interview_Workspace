package RandomPractice;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] nums = new int[] {0,1,0,3,12};
        moveZeroes(nums);
        printArray(nums);
    }

    public static int[] moveZeroes(int[] nums) {
        // edge case check
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Invalid Input !!!");
        }

        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                nums[left] = nums[right];
                left++;
            }
        }

        for (int i = left; i < nums.length; i++) {
            nums[i] = 0;
        }
        return nums;

    }
    public static void printArray(int[] nums) {
        // edge case check
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Invalid Input !!!");
        }

        for (Integer integer : nums) {
            System.out.print(integer + " ");

        }
        System.out.println();
    }
}
