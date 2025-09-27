package JPMC;

public class Singleton {
    public static void main(String[] args) {
        Singleton obj1 = Singleton.getInstance();
        obj1.show();

        Singleton obj2 = Singleton.getInstance();
        obj2.show();

        System.out.println(obj1 == obj2);
    }

    public void show() {
        System.out.println("Hello from Singleton !!!");
    }

    private static volatile Singleton instance;
    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) { // first check
            synchronized(Singleton.class) {
                if (instance == null) { // second check
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
