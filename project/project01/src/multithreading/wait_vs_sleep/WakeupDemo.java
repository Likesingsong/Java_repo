package multithreading.wait_vs_sleep;

public class WakeupDemo {

    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        // wait() 唤醒示例
        Thread waitThread = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("waitThread 进入等待");
                    lock.wait(2000);  // 超时2秒
                    System.out.println("waitThread 被唤醒或超时");
                } catch (InterruptedException e) {
                    System.out.println("waitThread 被中断");
                }
            }
        });

        // sleep() 唤醒示例
        Thread sleepThread = new Thread(() -> {
            System.out.println("sleepThread 进入休眠");
            try {
                Thread.sleep(2000);
                System.out.println("sleepThread 自然苏醒");
            } catch (InterruptedException e) {
                System.out.println("sleepThread 被中断唤醒");
            }
        });

        waitThread.start();
        sleepThread.start();

        // 使用 interrupt 唤醒
        Thread.sleep(1000);
        waitThread.interrupt();
        sleepThread.interrupt();
    }
}
