package EngineeringDigest.Multithreading.Threads;

public class MyThread1 extends Thread {
    public MyThread1(String name) {
        super(name);
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Priority: " + Thread.currentThread().getThreadGroup() + " - count: " + i);
            try{
                Thread.sleep(100);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        //MyThread1 t1 = new MyThread1("Ankan");

        MyThread1 low = new MyThread1("Low Priority Thread");
        MyThread1 medium = new MyThread1("Medium Priority Thread");
        MyThread1 high = new MyThread1("High Priority Thread");

        low.setPriority(Thread.MIN_PRIORITY);
        medium.setPriority(Thread.NORM_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);

        low.start();
        medium.start();
        high.start();
    }
}
