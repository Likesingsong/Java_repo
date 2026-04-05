package multithreading.state;

public class WaitState {
    public static void main(String[] args) {
        Object obj = new Object();
        Thread t = new Thread(() -> {
            synchronized (obj) {
                try {
                    obj.wait();
                    System.out.println("t is playing...");
                } catch (InterruptedException e) {
                    System.out.println("t wait catch InterruptedException");
                }
            }
        });

        t.start();

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println("main sleep catch InterruptedException");
        }
        System.out.println(t.getState()); // WAITING

        synchronized (obj) {
            obj.notify(); // 唤醒 t
        }
        try {
            t.join(); // 等待 t 结束
        } catch (InterruptedException e) {
            System.out.println("t join catch InterruptedException");
        }
    }
}
