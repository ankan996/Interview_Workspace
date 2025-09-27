package RandomPractice;

import java.util.HashMap;
import java.util.Map;

public class VowelConsonant {
    public static void main(String[] args) {

        String str = "Hello World 123!";


        Map<Character, Integer> vowelsMap = new HashMap<>();
        Map<Character, Integer> consonantsMap = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            // check if the character is a letter
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                // convert it to lower case
                ch = Character.toLowerCase(ch);
                if ("aeiou".contains(String.valueOf(ch))) {
                    vowelsMap.put(ch, vowelsMap.getOrDefault(ch, 0) + 1);
                } else {
                    consonantsMap.put(ch, consonantsMap.getOrDefault(ch, 0) + 1);
                }
            }
        }
        System.out.println("Printing vowels and their count :");
        for (char vowel : vowelsMap.keySet()) {
            System.out.println(vowel + " : " + vowelsMap.get(vowel));
        }


        System.out.println("Printing consonants and their count :");
        for (char consonant : consonantsMap.keySet()) {
            System.out.println(consonant + " : " + consonantsMap.get(consonant));
        }
    }
}
