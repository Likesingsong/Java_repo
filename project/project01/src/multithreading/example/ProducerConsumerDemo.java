package multithreading.example;

import java.util.LinkedList;

public class ProducerConsumerDemo {

    private static final LinkedList<Integer> buffer = new LinkedList<>();
    private static final int MAX_SIZE = 5;

    private static int next = 0;

    public static void main(String[] args) {
        Object lock = new Object();

        // 生产者
        new Thread(() -> {
            synchronized (lock) {
                while (true) {
                    while (buffer.size() == MAX_SIZE) {
                        System.out.println("buffer is full, productor is waiting...");
                        try {
                            lock.notifyAll();
                            lock.wait();
                        } catch (InterruptedException e) {
                            System.out.println("Product exception occur...");
                        }
                    }
                    buffer.add(++next);
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Product: " + next + " buffer size: " + buffer.size());
                }
            }
        }).start();

        // 消费者
        new Thread(() -> {
            synchronized (lock) {
                while (true) {
                    while (buffer.isEmpty()) {
                        System.out.println("buffer is empty, consumer is waiting...");
                        try {
                            lock.notifyAll();
                            lock.wait();
                        } catch (InterruptedException e) {
                            System.out.println("Consume exception occur...");
                        }
                    }
                    int value = buffer.removeFirst();
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Consume: " + value + " buffer rest: " + buffer);
                }
            }
        }).start();

    }
}
