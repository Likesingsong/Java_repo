package multithreading;

import javax.print.attribute.standard.PresentationDirection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class ThreadDemo2 {
    public static void main(String[] args) {
        /*
          创建一个可以获取线程执行结果的实现
          1. 创建一个类实现Callable接口，泛型传入返回值的类型
          2. 重写call方法
          <p>
          3. 创建类的对象
          4. 创建FutureTask对象，构造传入Callable接口引用
          5. 创建线程类Thread，传入FutureTask对象
         */
        MyCallable mc = new MyCallable();
        FutureTask<Integer> ft = new FutureTask<>(mc);

        Thread t = new Thread(ft);

        t.start();
        Integer res = 0;
        try {
            res = ft.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println(res);
        }

    }
}
