package CollectionTest;

import java.util.*;

public class Test5 {
    public static void main(String[] args) {
        /**
         * 班级里有N个学生
         * 要求：
         * 被点到的学生不会再被点到
         * 但是如果班级中所有的学生都点完了，需要重新开启第二轮点名
         */
        /**
         * 创建一个集合，将集合打乱后复制到新数组里面，点到名的移除集合，判断新集合是否为空 为空的情况下重新复制
         */
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P");

        int size = list.size();
        ArrayList newList = new ArrayList();

        Random random = new Random();
        for (int i1 = 0; i1 < 10; i1++) {
            System.out.print("第" + (i1 + 1) + "轮点名:" + " ");
            for (int i = 0; i < size; i++) {
                int index = random.nextInt(list.size());
                String remove = list.remove(index);
                newList.add(remove);
                System.out.print(remove + " ");
            }
            System.out.println();
            list.addAll(newList);
            newList.clear();
        }
    }
}