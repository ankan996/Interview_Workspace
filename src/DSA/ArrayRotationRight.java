package DSA;

public class ArrayRotationRight {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        rotateArray(nums, k);
        printArray(nums);
    }
    public static void rotateArray(int[] nums, int rotation) {
        int arrayLength = nums.length;
        rotation = rotation % arrayLength;

        // reverse the entire array
        reverseArray(nums, 0, arrayLength - 1);

        // reverse the array from 0 to (rotation - 1)
        reverseArray(nums, 0, rotation - 1);

        // reverse the array from (rotation till arrayLength)
        reverseArray(nums, rotation, arrayLength - 1);

    }
    public static void reverseArray(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public static void printArray(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
