package RandomPractice;

import java.util.HashMap;
import java.util.Map;

public class MostFrequentCharacter {
    public static void main(String[] args) {
        String input = "Java 123 Jaaj";
        char mostFrequentCharacter = getMostFrequentChar(input);
        System.out.println(mostFrequentCharacter);

    }

    public static char getMostFrequentChar(String input) {
        // edge case check
        if (input == null || input.isBlank()) {
            return '\0';
        }
        String cleanedInput = input.replaceAll("\\s", "").trim().toLowerCase();

        // create a map to store characters along with their frequency
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (int i = 0; i < cleanedInput.length(); i++) {
            char ch = cleanedInput.charAt(i);
            if (Character.isLetter(ch)) {
                frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
            }
        }

        // logic starts for finding out the most frequent character

        char maxChar = '\0';
        int maxCount = Integer.MIN_VALUE;

        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxChar = entry.getKey();
                maxCount = entry.getValue();
            }
        }
        return maxChar;
    }
}
