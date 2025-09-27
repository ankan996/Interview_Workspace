package Visa;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
    public static void main(String[] args) {
        String input = "Java 123";
        Map<Character, Integer> charCountMap = charCounter(input);
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }

    public static Map<Character, Integer> charCounter(String input) {
        Map<Character, Integer> characterIntegerMap = new HashMap<>();
        String filteredString = input.replaceAll("\\s", "").toLowerCase();
        for (int i = 0; i < filteredString.length(); i++) {
            char ch = filteredString.charAt(i);
            // check if the letter is not a digit
            if (Character.isLetter(ch)) {
                characterIntegerMap.put(ch, characterIntegerMap.getOrDefault(ch, 0) + 1);
            }
        }
        return characterIntegerMap;
    }
}
