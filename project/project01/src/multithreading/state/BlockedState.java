package multithreading.state;

public class BlockedState {

    public static void main(String[] args) throws InterruptedException {
        Object obj = new Object();
        Thread t = new Thread(() -> {
            synchronized (obj) {
                System.out.println("t is running...");
            }
        });
        synchronized (obj) {
            t.start();
            System.out.println("main is running...");
            Thread.sleep(500); // 睡眠500ms的作用是什么？ 确保子线程 t 有足够的时间启动并尝试获取 obj 的锁。
            System.out.println(t.getState()); // BLOCKED
        }
        /*
        为什么需要 sleep(500)？
          - 如果没有 Thread.sleep(500)，主线程可能会很快执行完 synchronized 块（释放锁），然后立即打印 t.getState()。
          - 此时线程 t 可能：
            还没来得及启动（虽然调用了 start()，但线程调度需要时间），
            或者刚启动但还没尝试获取锁。
            那么 t.getState() 可能返回的是 NEW 或 RUNNABLE，而不是我们期望观察到的 阻塞状态（BLOCKED）。
        加入 sleep(500) 后：
          - 主线程在
          持有锁的情况下睡 500 毫秒，
          - 给线程 t 充足的时间去启动并尝试获取 obj 的锁，
          - 由于锁被主线程占用，t 会被阻塞，进入 BLOCKED 状态。
            所以 System.out.println(t.getState()); 很可能输出：BLOCKED。
         */
    }
}
