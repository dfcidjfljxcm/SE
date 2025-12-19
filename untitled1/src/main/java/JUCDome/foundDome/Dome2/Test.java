package JUCDome.foundDome.Dome2;

public class Test {
    public static void main(String[] args) {
        //多线程第二种启动方式
        MyRunnable runnable = new MyRunnable();
        Thread th1 = new Thread(runnable);
        Thread th2 = new Thread(runnable);
        th1.setName("线程一");
        th2.setName("线程二");
        th1.start();
        th2.start();
    }
}
