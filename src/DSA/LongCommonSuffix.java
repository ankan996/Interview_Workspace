package DSA;

public class LongCommonSuffix {
    public static void main(String[] args) {
        String str1 = "helloworld";
        String str2 = "myworld";

        int i = str1.length() - 1;
        int j = str2.length() - 1;
        StringBuilder object = new StringBuilder();
        while (i >= 0 && j >= 0 && str1.charAt(i) == str2.charAt(j)) {
            object.append(str1.charAt(i));
            i--;
            j--;
        }
        System.out.println(object.reverse());
    }
}
