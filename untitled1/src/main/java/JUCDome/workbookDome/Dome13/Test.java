package JUCDome.workbookDome.Dome13;

public class Test {
    public static void main(String[] args) {
        /**
         * 抢红包
         * 假设：100块钱分成3个红包，现在5个人抢
         * 其中红包是共享数据
         * 5人是5条线程
         * 打印结果
         * xxx抢到xxx元
         * xxx抢到xxx元
         * xxx抢到xxx元
         * xxx抢到没抢到
         * xxx抢到没抢到
         */

        MyThread thread1 = new MyThread();
        MyThread thread2 = new MyThread();
        MyThread thread3 = new MyThread();
        MyThread thread4 = new MyThread();
        MyThread thread5 = new MyThread();

        thread1.setName("thread1");
        thread2.setName("thread2");
        thread3.setName("thread3");
        thread4.setName("thread4");
        thread5.setName("thread5");

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
    }
}