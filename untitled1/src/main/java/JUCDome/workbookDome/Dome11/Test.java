package JUCDome.workbookDome.Dome11;

public class Test {
    public static void main(String[] args) {
        /**
         * 有100份礼品，两人同时发送，当剩下的礼品小于10份的时候则不再送出
         * 利用多线程模拟该过程并将线程的名字和礼品数量打印出来
         */
        MyRunnable runnable = new MyRunnable();
        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable);
        thread1.setName("小明");
        thread2.setName("小红");

        thread1.start();
        thread2.start();

    }
}
