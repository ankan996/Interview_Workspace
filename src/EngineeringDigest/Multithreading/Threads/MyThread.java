package EngineeringDigest.Multithreading.Threads;

public class MyThread extends Thread {


    public void run() {
        System.out.println("Line no 5 - " + "RUNNING");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println("Line no 17 - " + t1.getState());
        t1.start();
        System.out.println("Line no 19 - " + t1.getState());
        //System.out.println(Thread.currentThread().getState());
        Thread.sleep(100);
        System.out.println("Line no 20 - " + t1.getState());
        t1.join();
        System.out.println("Line no 22 - " + t1.getState());
    }
}
