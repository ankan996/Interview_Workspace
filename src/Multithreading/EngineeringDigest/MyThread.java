package Multithreading.EngineeringDigest;

public class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread state from child class - " + "RUNNING");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println("Line no 16 - " + t1.getState());
        t1.start();
        System.out.println("Line no 19 - " + t1.getState());
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Line no 26 - " + t1.getState());
        t1.join();
        System.out.println("Line no 27 - " + t1.getState());
    }
}
