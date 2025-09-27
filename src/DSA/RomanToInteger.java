package DSA;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
    public static void main(String[] args) {
        Map<Character, Integer> romanMap = Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000
        );

        String input = "MCMXCIV";

        int totalValue = 0, currentValue = 0;
        for (int i = 0; i < input.length(); i++) {
            currentValue = romanMap.get(input.charAt(i));
            if (i < input.length() - 1 && currentValue < romanMap.get(input.charAt(i + 1))) {
                totalValue = totalValue - currentValue;
            } else {
                totalValue = totalValue + currentValue;
            }
        }
        System.out.println(totalValue);
    }
}
