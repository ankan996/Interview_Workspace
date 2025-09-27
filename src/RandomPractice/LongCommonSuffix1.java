package RandomPractice;

import java.util.Arrays;

public class LongCommonSuffix1 {
    public static void main(String[] args) {
        String[] inputString = {"running", "jogging", "walking"};
        String result = findLongestCommonSuffix(inputString);
        System.out.println(result);
    }
    public static String findLongestCommonSuffix(String[] inputString) {
        Arrays.sort(inputString);

        String s1 = inputString[0];
        String s2 = inputString[inputString.length - 1];

        int i = s1.length() - 1;
        int j = s2.length() - 1;

        StringBuilder sb = new StringBuilder();

        while (i >= 0 && j >= 0 && s1.charAt(i) == s2.charAt(j)) {
            sb.append(s1.charAt(i));
            i--;
            j--;
        }

        return sb.reverse().toString();

    }
}
