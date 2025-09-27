package Collections;

public class GenericArrayPrinter {
    public static void main(String[] args) {
        Integer[] intArray = {1,2,3};
        String[] strArray = {"Apple", "Banana", "Cherry"};
        Double[] dblArray = {1.1, 2.2, 3.3};
        printArray(intArray);
        printArray(strArray);
        printArray(dblArray);
    }

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.println("Element: " + element);
        }
    }


}
