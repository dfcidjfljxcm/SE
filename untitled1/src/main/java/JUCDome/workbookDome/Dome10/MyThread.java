package JUCDome.workbookDome.Dome10;

public class MyThread extends Thread {
    //电影票的数量
    static int ticket = 0;

    @Override
    public void run() {
        //核心代码块
        while (true) {
            synchronized (MyThread.class) {
                //判断电影票数量
                if (ticket < 1000) {
                    try {
                        //休眠时间
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    //数量充足 继续发放
                    ticket++;
                    System.out.println(getName() + "卖出第" + ticket + "张票");
                } else {
                    //停止发放
                    break;
                }
            }
        }
    }
}