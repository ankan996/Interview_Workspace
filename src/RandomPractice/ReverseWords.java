package RandomPractice;

public class ReverseWords {
    public static void main(String[] args) {
        String inputStr = "Ankan is a good boy.";
        String reverseWords = revWords(inputStr);
        System.out.println(reverseWords);
    }

    public static String revWords(String inputStr) {
        String[] words = inputStr.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            String filteredWords = word.replaceAll("[^A-Za-z]", "").trim();
            char[] ch = filteredWords.toCharArray();
            int start = 0, end = ch.length - 1;
            while (start < end) {
                char temp = ch[start];
                ch[start] = ch[end];
                ch[end] = temp;
                start++;
                end--;
            }
            result.append(new String(ch)).append(" ");
        }
        return result.toString();
    }
}