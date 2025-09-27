

public class Test1 {
    public static void main(String[] args) {
        int offset = 1;
        String input = "This is a test";

        StringBuilder result = new StringBuilder();

            for (Character ch : input.toCharArray()) {
                if (ch != ' ') {
                    ch = (char) (ch + offset);
                }
                result.append(ch);
            }

        System.out.println(result);
}}
