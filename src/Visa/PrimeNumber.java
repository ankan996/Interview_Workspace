package Visa;

public class PrimeNumber {
    public static void main(String[] args) {
        int input = 18;
        // check if the input is a prime number
        boolean result = isPrime(input);
        if (result) {
            System.out.println(input + " is a prime number.");
        } else {
            System.out.println(input + " is not a prime number.");
        }

        // print all prime numbers in range - input

        for (int i = 1; i <= input; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    public static boolean isPrime(int num) {
        if (num <= 0) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if ((num % i) == 0) {
                return false;
            }
        }
        return true;
    }
}
