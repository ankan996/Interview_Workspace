package RandomPractice;

import java.io.CharConversionException;
import java.util.HashMap;
import java.util.Map;

public class VC {
    public static void main(String[] args) {
        String str = "Hello World 123!";
        Map<Character, Integer> vowelsMap = new HashMap<>();
        Map<Character, Integer> consonantsMap = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // check if the character is a letter
            if (Character.isLetter(ch)) {
                // convert the character to lower case
                ch = Character.toLowerCase(ch);
                if ("aeiou".contains(String.valueOf(ch))) {
                    vowelsMap.put(ch, vowelsMap.getOrDefault(ch, 0) + 1);
                } else {
                    consonantsMap.put(ch, consonantsMap.getOrDefault(ch, 0) + 1);
                }
            }
        }
        System.out.println("Printing vowels and their counts ...");
        for (Character vowel : vowelsMap.keySet()) {
            System.out.println(vowel + " - " + vowelsMap.get(vowel));
        }
        System.out.println("Printing consonants and their counts ...");
        for (Character consonant : consonantsMap.keySet()) {
            System.out.println(consonant + " - " + consonantsMap.get(consonant));
        }
    }
}
