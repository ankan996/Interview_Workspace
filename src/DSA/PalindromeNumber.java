package DSA;

public class PalindromeNumber {
    public static void main(String[] args) {
        int input = 123;
        boolean result = isPalindrome(input);
        System.out.println(result);
    }

    public static boolean isPalindrome(int nums) {
        int original = nums;
        int lastDigit = 0;
        int reversed = 0;

        if (nums < 0) {
            return false;
        }
        while (nums != 0) {
            lastDigit = nums % 10;

            // boundary check to prevent overflow and underflow
            if (reversed > (Integer.MAX_VALUE/10) || reversed < (Integer.MIN_VALUE/10)) {
                return false;
            }

            reversed = (reversed * 10) + lastDigit;
            nums = nums / 10;
        }

        return original == reversed;

    }
}
