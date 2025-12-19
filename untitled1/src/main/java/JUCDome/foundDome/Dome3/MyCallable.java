package JUCDome.foundDome.Dome3;

import java.util.concurrent.Callable;

public class MyCallable implements Callable {
    //返回值：表示多线程运行的结果
    @Override
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum = sum + i;
        }
        return sum;
    }
}