package RandomPractice;

public class PrimeCheck3 {
    public static void main(String[] args) {
        int number = 18;

        boolean result = isPrime(number);
        System.out.println(result);

        // print all prime nos between 1 and 10
        for (int i = 1; i <= 10; i++) {
            if (isPrime(i)) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    public static boolean isPrime(int number) {
        if (number <= 0) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if ((number % i) == 0) {
                return false;
            }
        }
        return true;
    }
}
