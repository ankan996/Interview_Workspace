package EngineeringDigest.Multithreading.Threads;

public class MyThread2 extends Thread {
    public void run() {
        while (true) {
            System.out.println("Hello World !!!");
        }
    }

    public static void main(String[] args) {
        MyThread2 t1 = new MyThread2();
        t1.setDaemon(true);
        MyThread2 t2 = new MyThread2();
        t2.start();
        t1.start();
        System.out.println("Main done !!!");
    }
}
