package RandomPractice;

public class PrimeCheck2 {
    public static void main(String[] args) {

        int input = 17;
       boolean result = isPrime(input);
        System.out.println(result);

        for (int i = 1; i <= 10; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
            System.out.println();
        }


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
