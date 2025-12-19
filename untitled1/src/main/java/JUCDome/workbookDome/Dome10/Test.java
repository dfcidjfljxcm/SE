package JUCDome.workbookDome.Dome10;

public class Test {
    public static void main(String[] args) {
        /**
         * 练习一：
         * 一共有1000张电影票，可以在两个窗口领取，假设每次领取时间为3秒
         * 要求：请用多线程模拟卖票过程并打印剩余电影票的数量
         */
        MyThread thread1 = new MyThread();
        MyThread thread2 = new MyThread();

        thread1.setName("窗口一");
        thread2.setName("窗口二");

        thread1.start();
        thread2.start();
    }
}
