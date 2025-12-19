package CollectionTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Test3 {
    public static void main(String[] args) {
        /**
         * 班级里有N个学生，实现随机点名器 Test3
         */
        ArrayList<String> list = new ArrayList<String>();
        Collections.addAll(list, "a", "b", "c", "d", "e", "f", "g", "h");

        //打乱添加的元素
        Collections.shuffle(list);
        System.out.println(list);
        //随机抽取
        Random rand = new Random();
        int index = rand.nextInt(list.size());
        String string = list.get(index);
        System.out.println(string);
    }
}