package multithreading.state;

public class TerminalState {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("t throw InterruptedException");
            }
        });
        t.start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("main throw InterruptedException");
        }
        System.out.println(t.getState()); // TERMINATED
    }
}
