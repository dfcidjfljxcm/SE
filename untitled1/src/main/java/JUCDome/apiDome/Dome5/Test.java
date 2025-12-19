package JUCDome.apiDome.Dome5;

public class Test {
    public static void main(String[] args) {

        MyThread th1 = new MyThread();
        MyThread th2 = new MyThread();
        MyThread th3 = new MyThread();

        th1.setName("th1");
        th2.setName("th2");
        th3.setName("th3");

        th1.start();
        th2.start();
        th3.start();
    }
}
