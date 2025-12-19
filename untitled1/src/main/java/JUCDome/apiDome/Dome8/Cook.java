package JUCDome.apiDome.Dome8;

public class Cook extends Thread {

    @Override
    public void run() {
        /**
         * 1.循环
         * 2.同步代码块
         * 3.判断共享数据是否到了末尾（到了末尾）
         * 4.判断共享数据是否到了末尾（没有到末尾，执行核心代码块）
         */
        while (true) {
            synchronized (Desk.lock) {
                if (Desk.count == 0) {
                    break;
                } else {
                    //判断桌子上有没有面条
                    if (Desk.foodFlog == 1) {
                        //等待吃货吃完面条
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        //面条吃完了做面条
                        System.out.println("做面条");
                        Desk.foodFlog = 1;
                        //唤醒吃货线程
                        Desk.lock.notifyAll();
                    }
                }
            }
        }
    }
}
