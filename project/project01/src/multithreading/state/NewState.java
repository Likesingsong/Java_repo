package multithreading.state;

public class NewState {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {});
        System.out.println(t.getState()); // NEW
    }
}
