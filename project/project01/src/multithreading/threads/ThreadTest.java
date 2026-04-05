package multithreading.threads;

public class ThreadTest {
    private static final int STEP = 100;

    public static void main(String[] args) {
        MyJob job = new MyJob();
        job.start();
        for (int i = 0; i < STEP; i++) {
            System.out.println("main run: " + i);
        }
    }
}

class MyJob extends Thread {
    private static final int STEP = 100;

    @Override
    public void run() {
        for (int i = 0; i < STEP; i++) {
            System.out.println("job run: " + i);
        }
    }
}
