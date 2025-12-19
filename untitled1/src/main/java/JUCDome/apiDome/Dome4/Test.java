package JUCDome.apiDome.Dome4;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        MyThread thread = new MyThread();

        MyThread.sleep(1000*10);
        thread.start();
    }
}
