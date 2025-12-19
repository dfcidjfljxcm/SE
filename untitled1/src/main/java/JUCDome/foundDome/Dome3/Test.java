package JUCDome.foundDome.Dome3;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class Test {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        //多线程的第三种实现方式
        MyCallable callable = new MyCallable();

        /**
         * 管理多线程运行的结果
         */
        FutureTask<Integer> ft = new FutureTask(callable);
        Thread thread = new Thread(ft);
        thread.start();

        System.out.println(ft.get());

    }
}
