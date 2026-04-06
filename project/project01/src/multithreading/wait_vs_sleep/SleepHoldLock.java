package multithreading.wait_vs_sleep;

public class SleepHoldLock {

    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Thread-1 获取锁");
                try {
                    System.out.println("Thread-1 调用 sleep()，不释放锁");
                    Thread.sleep(3000);  // 不释放锁
                    System.out.println("Thread-1 苏醒");
                } catch (InterruptedException e) {
                    System.out.println("Thread-1 InterruptedException occur...");
                }
                System.out.println("Thread-1 释放锁，退出");
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                Thread.sleep(500);  // 确保 t1 先启动
            } catch (InterruptedException e) {
                System.out.println("Thread-2 InterruptedException occur...");
            }
            System.out.println("Thread-2 尝试获取锁...");
            synchronized (lock) {
                System.out.println("Thread-2 获取锁");
            }
            System.out.println("Thread-2 释放锁，退出");
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
