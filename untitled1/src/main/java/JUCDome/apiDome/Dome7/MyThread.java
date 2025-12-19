package JUCDome.apiDome.Dome7;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MyThread extends Thread {

    static int ticket = 0;

    //创建Lock锁
    static final Lock lock = new ReentrantLock();


    @Override
    public void run() {
        while (true) {
            //上锁
            lock.lock();
            try {
                Thread.sleep(100);
                if (ticket < 100) {
                    String name = Thread.currentThread().getName();
                    ticket++;
                    System.out.println(name + "正在卖第" + ticket + "张票！！！");
                } else {
                    break;
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                //关锁
                lock.unlock();
            }


        }
    }
}