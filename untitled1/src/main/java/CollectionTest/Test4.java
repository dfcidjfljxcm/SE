package CollectionTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Test4 {
    public static void main(String[] args) {
        /**
         * 班级里有N个学生
         * 要求：
         * 70%的概率随机到男生
         * 30%的概率随机到女生
         */
        ArrayList<String> manList = new ArrayList<String>();
        ArrayList<String> womanList = new ArrayList<>();
        Collections.addAll(manList, "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0");
        Collections.addAll(womanList, "A1", "B1", "C1", "D1", "E1", "F1", "G1");
        Collections.shuffle(manList);
        Collections.shuffle(womanList);
        int[] arr = {1, 1, 1, 0, 0, 0, 0, 0, 0, 0};
        Random rand = new Random();
        int womanCount = 0;
        int manCount = 0;
        for (int i = 0; i < 10000000; i++) {
            int index = rand.nextInt(arr.length);
            //判断随机数对应的arr数组取到的值是0还是1
            if (arr[index] == 1) {
                //表示随机到了女性
//                System.out.println(womanList.get(0));
                womanCount++;
            } else {
                //随机到了男性
//                System.out.println(manList.get(0));
                manCount++;
            }
        }
        System.out.println("Woman: " + womanCount);
        System.out.println("man: " + manCount);
    }
}
