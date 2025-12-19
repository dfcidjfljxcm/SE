package JUCDome.workbookDome.Dome12;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class MyCallable implements Callable {

    int sum;

    /**
     * 同时开启两个线程，共同获取1-100之间的所有数字
     *          * 要求：将输出所有的奇数
     * @return
     */
    @Override
    public Integer call() {
        return sum;
    }
}
