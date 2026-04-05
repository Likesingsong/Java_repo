package multithreading.state;

public class RunState {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("playing...");
            }
        });
        t.start();
        System.out.println(t.getState()); // RUNNABLE
    }
}
