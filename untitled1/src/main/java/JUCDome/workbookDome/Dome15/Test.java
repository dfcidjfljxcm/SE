package JUCDome.workbookDome.Dome15;

import java.util.ArrayList;
import java.util.Collections;

public class Test {
    public static void main(String[] args) {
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



        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list, 10, 5, 20, 50, 100, 200, 500, 800, 2, 80, 300, 700);

        MyThread thread1 = new MyThread(list);
        MyThread thread2 = new MyThread(list);

        thread1.setName("抽奖箱一");
        thread2.setName("抽奖箱二");

        thread1.start();
        thread2.start();
    }
}