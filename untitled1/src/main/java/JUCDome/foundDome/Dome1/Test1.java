package JUCDome.foundDome.Dome1;

public class Test1 {
    public static void main(String[] args) {

        //多线程实现方式一
        MyThread th1 = new MyThread("线程一");
        MyThread th2 = new MyThread("线程二");


        //设置线程的优先级 最大是10，最小是1
        th1.setPriority(10);
//        System.out.println(th1.getPriority());
        th2.setPriority(1);
        th1.start();
        th2.start();
    }
}
