package JUCDome.workbookDome.Dome16;

import JUCDome.workbookDome.Dome15.MyThread;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class Test {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        /**
         * 抽奖池 存放了奖励金额
         * 奖项：{10,5,20,50,100,200,500,800,2,80,300,700}
         * 创建两个抽奖箱（线程） 抽奖箱一 抽奖箱二
         * 随机从抽奖池中获取奖项元素并打印在控制台上，格式
         * 每次抽出一个奖项就打印一个随机
         * 抽奖箱一又产生了一个10元大奖
         * 抽奖箱一又产生了一个100元大奖
         * 抽奖箱一又产生了一个200元大奖
         * 抽奖箱一又产生了一个800元大奖
         * 抽奖箱二又产生了一个700元大奖
         *
         */


        /**
         * 每次抽的过程中，不打印，抽完时一次性打印（随机）
         * 在此次抽奖过程中，抽奖箱1总共产生x个奖项
         * 分别是xxx xxx xxx  xxx 最高奖项为xxx元，总计额为xxx元
         *
         * 在此次抽奖过程中，抽奖箱2总共产生x个奖项
         * 分别是xxx xxx xxx  xxx 最高奖项为xxx元，总计额为xxx元
         */

        //比较两个线程  获取集合最大值


        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list, 10, 5, 20, 50, 100, 200, 500, 800, 2, 80, 300, 700);

        MyCallable callable = new MyCallable(list);


        FutureTask<Integer> ft1 = new FutureTask(callable);
        FutureTask<Integer> ft2 = new FutureTask(callable);
        Thread thread1 = new Thread(ft1);
        Thread thread2 = new Thread(ft2);

        thread1.setName("抽奖箱一");
        thread2.setName("抽奖箱二");

        thread1.start();
        thread2.start();

        System.out.println(ft1.get());//线程一
        System.out.println(ft2.get());//线程二

        System.out.println(Math.max(ft1.get(), ft2.get()));
    }
}