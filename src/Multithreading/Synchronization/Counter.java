package Multithreading.Synchronization;

public class Counter {

    private int count = 0;

    public void increment() {
        synchronized(Counter.class) {
            count++;
        }
    }

    public int getCount() {
        return count;
    }

}
