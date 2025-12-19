package arraysSort;

import java.util.ArrayList;

public class Test4 {
    public static void main(String[] args) {
        //爬楼梯  一次爬一个台阶或者两个台阶 请问爬到第20阶有多少爬法


        System.out.println(fnu(20));
        System.out.println("======================");
        //爬楼梯  一次爬一个台阶或者两个台阶或者三个台阶 请问爬到第20阶有多少爬法
        System.out.println(fn(20));

    }

    public static int fnu(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        return fnu(n - 1) + fnu(n - 2);
    }

    public static int fn(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        if (n == 3) {
            return 4;
        }
        return fn(n - 1) + fn(n - 2)+fn(n - 3);
    }
}
