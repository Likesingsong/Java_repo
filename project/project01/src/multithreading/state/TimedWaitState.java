package multithreading.state;

public class TimedWaitState {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("t wait catch InterruptedException");
            }
        });

        t.start();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println("t wait catch InterruptedException");
        }

        System.out.println(t.getState()); // TIMED_WAITING
    }
}
