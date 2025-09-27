package DSA;

public class InterviewQuestion {
    public static void main(String[] args) {
        String message = "hello";
        modifyString(message);
        System.out.println(message);  // What prints here?
    }

    private static void modifyString(String text) {
        text = "goodbye";
    }
}