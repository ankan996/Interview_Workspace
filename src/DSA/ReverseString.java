package DSA;

public class ReverseString {
    public static void main(String[] args) {
        String input = "Ankan";
        String reversedString = getReversedString(input);
        System.out.println(reversedString);

    }

    public static String getReversedString(String input) {
        // edge case check
        if (input.isBlank()) {
            return "Invalid Input";
        }

        String filteredString = input.replaceAll("[^A-Za-z]", "").trim().toLowerCase();
        char[] ch = filteredString.toCharArray();

        int start = 0;
        int end = ch.length - 1;

        while (start < end) {
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;
            start++;
            end--;
        }
        return new String(ch);
    }
}
