package JUCDome.workbookDome.Dome14;

import java.util.ArrayList;
import java.util.Collections;

public class MyThread extends Thread {
    ArrayList<Integer> list;

    //线程一
    static ArrayList<Integer> rList1 = new ArrayList<>();

    //线程二
    static ArrayList<Integer> rList2 = new ArrayList<>();

    public MyThread(ArrayList<Integer> list) {
        this.list = list;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (MyThread.class) {
                if (list.isEmpty()) {
                    //抽奖完毕,打印抽奖信息
                    if (getName().equals("抽奖箱一")) {
                        System.out.println("在此次抽奖过程中，抽奖箱1总共产生" + rList1.size() + "个奖项");
                        printList(rList1);
                    } else {
                        System.out.println("在此次抽奖过程中，抽奖箱2总共产生" + rList2.size() + "个奖项");
                        printList(rList2);
                    }
                    break;
                } else {
                    Collections.shuffle(list);
                    Integer remove = list.remove(0);
//                    //抽奖箱二又产生了一个700元大奖
//                    System.out.println(getName() + "又产生了一个" + remove + "元大奖");
                    if (getName().equals("抽奖箱一")) {
                        rList1.add(remove);
                    } else {
                        rList2.add(remove);
                    }
                }
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * 创建一个打印抽奖信息的方法
     * 每次抽的过程中，不打印，抽完时一次性打印（随机）
     * 在此次抽奖过程中，抽奖箱1总共产生x个奖项
     * 分别是xxx xxx xxx  xxx 最高奖项为xxx元，总计额为xxx元
     * 在此次抽奖过程中，抽奖箱2总共产生x个奖项
     * 分别是xxx xxx xxx  xxx 最高奖项为xxx元，总计额为xxx元
     */
    public static void printList(ArrayList<Integer> list) {
//        Collections.shuffle(list);
        Collections.sort(list);
        Integer max = Collections.max(list);
        int sum = 0;
        for (Integer i : list) {
            sum = sum + i;
        }
        System.out.print("分别是");
        for (Integer i : list) {
            System.out.print(i + " ");
        }
        System.out.println("最高奖项为" + max + ",总计额为" + sum + "元");
    }

}
