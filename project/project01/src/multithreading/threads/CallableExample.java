package multithreading.threads;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

// 步骤1：实现 Callable 接口
class MyTask implements Callable<String> {
    private final long duration; // 模拟耗时操作的时间（毫秒）

    public MyTask(long duration) {
        this.duration = duration;
    }

    @Override
    public String call() throws Exception {
        System.out.println("任务开始执行...");
        Thread.sleep(duration); // 模拟耗时操作
        return "任务完成，耗时 " + duration + " 毫秒";
    }
}

public class CallableExample {
    public static void main(String[] args) {
        // 步骤2：创建 Callable 实例
        Callable<String> callable = new MyTask(2000);

        // 步骤3：用 FutureTask 包装 Callable
        FutureTask<String> futureTask = new FutureTask<>(callable);

        // 步骤4：创建 Thread 并传入 FutureTask
        Thread thread = new Thread(futureTask, "MyThread");

        // 步骤5：启动线程
        thread.start();

        // 主线程可以做其他事情
        System.out.println("主线程继续执行其他任务...");

        try {
            // 步骤6：获取线程执行结果（会阻塞直到任务完成）
            String result = futureTask.get();
            System.out.println("线程返回结果: " + result);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
