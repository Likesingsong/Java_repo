package multithreading;

public class CalcThread extends Thread {
    private final int sum1;
    private final int sum2;
    public CalcThread(int sum1, int sum2) {
        this.sum1 = sum1;
        this.sum2 = sum2;
    }

    @Override
    public void run() {
        super.run();
        System.out.println("sum1 + sum2 = " + (sum1 + sum2));
    }
}
