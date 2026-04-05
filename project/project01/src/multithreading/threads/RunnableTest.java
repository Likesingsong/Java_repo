package multithreading.threads;

public class RunnableTest {
    private static final int STEP = 100;

    public static void main(String[] args) {
        MyAnotherJob job = new MyAnotherJob();
        Thread t = new Thread(job);
        t.start();
        for (int i = 0; i < STEP; i++) {
            System.out.println("main run: " + i);
        }
    }
}

class MyAnotherJob implements Runnable {
    private static final int STEP = 100;

    @Override
    public void run() {
        for (int i = 0; i < STEP; i++) {
            System.out.println("job run: " + i);
        }
    }
}
