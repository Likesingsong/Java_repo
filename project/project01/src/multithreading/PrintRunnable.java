package multithreading;

public class PrintRunnable implements Runnable {
    private final String info;

    public PrintRunnable(String info) {
        this.info = info;
    }

    @Override
    public void run() {
        Thread t = Thread.currentThread();
        for (int i = 0; i < 100; i++) {
            System.out.println(t.getName() + info);
        }
    }
}
