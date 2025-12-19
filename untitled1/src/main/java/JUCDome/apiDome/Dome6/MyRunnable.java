package JUCDome.apiDome.Dome6;

public class MyRunnable implements Runnable {

    int ticket = 0;

    @Override
    public void run() {
        while (true) {

            if (method()) break;

        }
    }

    private synchronized boolean method() {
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
            return true;
        }
        return false;
    }
}
