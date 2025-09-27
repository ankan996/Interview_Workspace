package RandomPractice;

public class PrimeCheck1 {
    public static void main(String[] args) {
        // check if a given number is RandomPractice.prime
        int number = 17;
        if (isPrime(number)) {
            System.out.println(number + " is a prime number.");
        } else System.out.println(number + " is not a prime number.");

        // print all prime numbers between 1 and 10
        System.out.println("Printing prime numbers between 1 to 10...");
        for (int i = 1; i <= 10; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    public static boolean isPrime(int n) {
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
