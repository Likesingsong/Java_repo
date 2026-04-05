package multithreading;

public class ThreadDemo {
    public static void main(String[] args) {
        // 第一种方式
        CalcThread ct = new CalcThread(2, 4);
        ct.start();

        // 第二种方式
        PrintRunnable printRunnable1 = new PrintRunnable("runnable 1 run");
        PrintRunnable printRunnable2 = new PrintRunnable("runnable 2 run");

        Thread print1Thread = new Thread(printRunnable1);
        Thread print2Thread = new Thread(printRunnable2);

        print1Thread.setName("线程1 ");
        print2Thread.setName("线程2 ");
        print1Thread.start();
        print2Thread.start();
    }
}
