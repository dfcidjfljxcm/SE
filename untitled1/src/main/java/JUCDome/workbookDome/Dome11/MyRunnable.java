package JUCDome.workbookDome.Dome11;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MyRunnable implements Runnable {
    int ticket = 100;
    Lock lock = new ReentrantLock();

    @Override
    public void run() {
        while (true) {
            //上锁
            lock.lock();
            try {
                //礼品数量小于10份停止发放
                if (ticket > 9) {
                    Thread.sleep(100);
                    Thread thread = Thread.currentThread();
                    System.out.println(thread.getName() + "发放了一份礼品");
                    System.out.println("还有" + ticket--);
                } else {
                    break;
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                lock.unlock();
            }
        }
    }

//    public void run() {
//        while (true) {
//            //上锁
//            lock.lock();
//            try {
//                Thread.sleep(100);
//                if (ticket < 10) {
//                    break;
//                } else {
//
//                    String name = Thread.currentThread().getName();
//                    System.out.println(name + "发放了一份礼品");
//                    System.out.println("还有" + ticket--);
//                }
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            } finally {
//                //关锁
//                lock.unlock();
//            }
//        }
//    }
}