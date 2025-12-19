package JUCDome.apiDome.Dome5;

public class MyThread extends Thread {

    static int ticket = 0;

    //锁对象 任意的 但是必须唯一
    static final Object lock = new Object();

    @Override
    public void run() {
        while (true) {
            synchronized (lock) {
                if (ticket < 100) {
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    String name = Thread.currentThread().getName();
                    ticket++;
                    System.out.println(name + "正在卖第" + ticket + "张票！！！");
                } else {
                    break;
                }
            }
        }
    }
}