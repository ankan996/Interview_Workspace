package RandomPractice;

public class prime {
    public static void main(String[] args) {
        int input = 10;
        boolean result = isPrime(input);
        System.out.println(result);

    }

    public static boolean isPrime(int input) {
        if (input <= 0) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(input); i++) {
            if ((input % i) == 0) {
                return false;
            }
        }
        return true;
    }

}
