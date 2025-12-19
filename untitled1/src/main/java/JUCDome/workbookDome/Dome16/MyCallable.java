package JUCDome.workbookDome.Dome16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;

public class MyCallable implements Callable<Integer> {
    ArrayList<Integer> list;

    public MyCallable(ArrayList<Integer> list) {
        this.list = list;
    }


//    @Override
//    public void run() {
//        ArrayList<Integer> boxList = new ArrayList<>();
//        while (true) {
//            synchronized (MyThread.class) {
//                if (list.isEmpty()) {
//                    //抽奖完毕,打印抽奖信息
//                    System.out.println("在此次抽奖过程中，抽奖箱1总共产生" + boxList.size() + "个奖项");
//                    printList(boxList);
//                    break;
//                } else {
//                    Collections.shuffle(list);
//                    Integer remove = list.remove(0);
////                    抽奖箱二又产生了一个700元大奖
////                    System.out.println(getName() + "又产生了一个" + remove + "元大奖");
//                    boxList.add(remove);
//                }
//            }
//            try {
//                Thread.sleep(500);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//    }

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

    @Override
    public Integer call() throws Exception {
        ArrayList<Integer> boxList = new ArrayList<>();
        while (true) {
            synchronized (MyCallable.class) {
                if (list.isEmpty()) {
//                    //抽奖完毕,打印抽奖信息
                    System.out.println("在此次抽奖过程中，抽奖箱1总共产生" + boxList.size() + "个奖项");
                    printList(boxList);
                    break;
                } else {
                    Collections.shuffle(list);
                    Integer remove = list.remove(0);
                    boxList.add(remove);
                }
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        if (boxList == null) {
            return null;
        } else {
            return Collections.max(boxList);
        }
    }
}