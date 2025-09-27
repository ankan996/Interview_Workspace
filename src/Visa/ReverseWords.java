package Visa;

public class ReverseWords {
    public static void main(String[] args) {
        String input = "Hello Ankan";
        String[] words = input.split(" ");

        // pick one word from the String array and reverse it in-place
        // and append it to the String Builder object

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            char[] ch = word.toCharArray();
            int start = 0;
            int end = word.length() - 1;
            while (start < end) {
                char temp = ch[start];
                ch[start] = ch[end];
                ch[end] = temp;
                start++;
                end--;
            }
            result.append(new String(ch)).append(" ");
        }
        System.out.println(result.toString());
    }
}
