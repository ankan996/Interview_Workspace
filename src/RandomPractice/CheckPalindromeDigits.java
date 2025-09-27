package RandomPractice;

public class CheckPalindromeDigits {
    public static void main(String[] args) {
        int num = 121;
        boolean result = checkPalindrome(num);
        System.out.println(result);
    }
    public static boolean checkPalindrome(int num) {

        int lastDigit = 0, reverseDigit = 0, originalNumber = num;
        while (num != 0) {
            lastDigit = num % 10;
            // check for boundary conditions for overflow and underflow
            if (reverseDigit > Integer.MAX_VALUE/10 ||
            reverseDigit < Integer.MIN_VALUE/10) {
                return false;
            }
            reverseDigit = (reverseDigit * 10) + lastDigit;
            num = num / 10;
        }

        return originalNumber == reverseDigit;

    }
}