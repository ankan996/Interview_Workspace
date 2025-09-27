package Visa;

import java.util.HashMap;
import java.util.Map;

public class VowelConsonant {
    public static void main(String[] args) {

        String str = "Hello World 123!";

        Map<Character, Integer> vowelsMap = new HashMap<>();
        Map<Character, Integer> consonantsMap = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            // pick one character at a time
            char ch = str.charAt(i);
            // check if the character is a letter
            if (Character.isLetter(ch)) {
                //check if it is a vowel or a consonant
                if ("aeiou".contains(String.valueOf(ch))) {
                    vowelsMap.put(ch, vowelsMap.getOrDefault(ch, 0) + 1);
                } else {
                    consonantsMap.put(ch, consonantsMap.getOrDefault(ch, 0) + 1);
                }
            }
        }

        System.out.println("Printing vowels and their counts ...");
        for (Map.Entry<Character, Integer> entry : vowelsMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("Printing consonants and their counts ...");
        for (Map.Entry<Character, Integer> entry : consonantsMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }
}
