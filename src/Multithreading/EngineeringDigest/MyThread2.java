package Multithreading.EngineeringDigest;

public class MyThread2 extends Thread {

    public MyThread2(String name) {
        super(name);
    }


    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(
                    Thread.currentThread().getName() +
                    " - Priority: " + Thread.currentThread().getPriority() +
                    " - Count: " + i
                    );
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {

        MyThread2 low = new MyThread2("Low Priority");
        MyThread2 medium = new MyThread2("Medium Priority");
        MyThread2 high = new MyThread2("High Priority");

        low.setPriority(Thread.MIN_PRIORITY);
        medium.setPriority(Thread.NORM_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);

        low.start();
        medium.start();
        high.start();
    }

}
