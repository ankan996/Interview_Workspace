package DSA;

public class ReverseInteger {
    public static void main(String[] args) {
        int input = 123;
        int reversed = revInt(input);
        System.out.println(reversed);
    }
    public static int revInt(int num) {
        int lastDigit = 0, reversed = 0;
        while (num != 0) {
            lastDigit = num % 10;
            // boundary check to prevent overflow and underflow
            if (reversed > (Integer.MAX_VALUE / 10) || reversed < (Integer.MIN_VALUE / 10)) {
                return 0;
            }
            reversed = (reversed * 10) + lastDigit;
            num = num / 10;
        }
        return reversed;
    }
}
