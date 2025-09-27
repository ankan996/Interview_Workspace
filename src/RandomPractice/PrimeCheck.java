package RandomPractice;

public class PrimeCheck {
    public static void main(String[] args) {
        // check if a number is a RandomPractice.prime number
        int number = 16;

        if (isPrime(number)) {
            System.out.println(number + " is a RandomPractice.prime number.");
        } else System.out.println(number + " is not a RandomPractice.prime number.");


        // print all RandomPractice.prime number between 1 to 10
        for (int i = 1; i <= 10; i++) {
            if (isPrime(i)) {
                System.out.println(i + " ");
            }
        }

    }
    // method to check if a number is RandomPractice.prime
    public static boolean isPrime(int n) {
        // 0 and 1 are not RandomPractice.prime numbers
        if (n <= 0) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if ((n % i) == 0) {
                return false;
            }
        }

        return true;
    }
}
