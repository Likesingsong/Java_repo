package multithreading.wait_vs_sleep;

public class WaitReleaseLock {

    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Thread-1 获取锁");
                try {
                    System.out.println("Thread-1 调用 wait()，释放锁");
                    lock.wait();  // 释放锁，进入等待
                    System.out.println("Thread-1 被唤醒，重新获取锁");
                } catch (InterruptedException e) {
                    System.out.println("Thread-1 InterruptedException occur...");
                }
                System.out.println("Thread-1 释放锁，退出");
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Thread-2 获取锁");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("Thread-2 InterruptedException occur...");
                }
                System.out.println("Thread-2 调用 notify()");
                lock.notify();  // 唤醒等待的线程
                System.out.println("Thread-2 释放锁，退出");
            }
        });

        t1.start();
        Thread.sleep(100);  // 确保 t1 先获取锁
        t2.start();

        t1.join();
        t2.join();
    }
}
