package Visa;

public class ReverseString {
    public static void main(String[] args) {
        String input = "mohor";
        String reversedString = revString(input);
        System.out.println(reversedString);
    }
    public static String revString(String input) {

        // edge case check
        if (input.isBlank()) {
            return "Invalid input";
        }

        int start = 0;
        int end = input.length() - 1;
        char[] ch = input.toCharArray();

        while (start < end) {
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;
            start++;
            end--;
        }

        // convert to a String and return
        return new String(ch);

    }
}
