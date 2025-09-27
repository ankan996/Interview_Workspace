package RandomPractice;

import java.util.Arrays;

public class LongestCommonPrefix1 {
    public static void main(String[] args) {
        String[] inputString = {"flower", "flow", "flight"};
        String result = findLCP(inputString);
        System.out.println(result);
    }
    public static String findLCP(String[] inputString) {
        Arrays.sort(inputString);
        int index = 0;
        String s1 = inputString[0];
        String s2 = inputString[inputString.length - 1];

        while (index < s1.length() && index < s2.length()) {
            if (s1.charAt(index) == s2.charAt(index)) {
                index++;
            } else {
                break;
            }
        }

        return s1.substring(0, index);

    }
}
