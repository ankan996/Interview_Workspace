package Multithreading.EngineeringDigest;

public class MyThread5 extends Thread {
    @Override
    public void run() {
        while (true) {
            System.out.println("Hello World !");
        }
    }

    public static void main(String[] args) {
        MyThread5 myThread5 = new MyThread5();
        myThread5.setDaemon(true);

        MyThread5 t1 = new MyThread5();
        t1.start();


        myThread5.start();
        System.out.println("Main done !");
    }
}
