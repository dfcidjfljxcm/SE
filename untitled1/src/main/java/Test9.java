import java.util.Random;
import java.util.Scanner;

public class Test9 {
    public static void main(String[] args) {
//        /**
//         * 朋友聚会的时候可能会玩一个游戏：逢7过
//         *游戏规则：从任意一个数字开始报数，当你要报的数字是包含7或者是7的倍数时都要说过：过
//         * 使用程序在控制台打印出1-100之间的满足逢七必过规则的数据
//         * 举例：1 2 3 4 5 6 过 8 9 10 11 12 13 过 15 16 过 18 ...
//         */
//        for (int i = 1; i <= 100; i++) {
//
//            if (i % 10 == 7 || i / 10 % 10 == 7 || i %7 == 0) {
//                System.out.println("过");
//            } else {
//                System.out.println(i);
//            }
//        }
//        /**
//         * 键盘录入一个大于等于2的整数 x ，计算并返回 x 的 平方根 。结果只保留整数部分 ，小数部分将被舍去 。
//         */
//        Scanner sc = new Scanner(System.in);
//        System.out.println("输入一个大于等于2的整数x");
//        int x = sc.nextInt();
//        //5
//        for (int i = 1; i < x; i++) {
//            if (i * i == x) {
//                System.out.println(i);
//                break;
//            }
//            if (i * i > x) {
//                System.out.println(i - 1);
//                break;
//            }
//        }

//        /**
//         * 键盘录入一个正整数 x ，判断该整数是否为一个质数。
//         */
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
//        //默认num是质数
//        boolean flag = true;
//        for (int i = 2; i < num; i++) {
//            if (num % i == 0) {
//                flag = false;
//            }
//        }
//        if (flag) {
//            System.out.println(num + "是质数");
//        } else {
//            System.out.println(num + "不是质数");
//        }
        /**
         * 程序自动生成一个1-100之间的随机数，在代码中使用键盘录入去猜出这个数字是多少？
         * 要求：
         * 使用循环猜，一直猜中为止。
         */
        Random rand = new Random();
        int num = rand.nextInt(101);
        Scanner sc = new Scanner(System.in);
        while (true) {
            int sum = sc.nextInt();
            if (num == sum) {
                System.out.println("猜对了");
                break;
            } else if (sum > num) {
                //输入的值比随机数大，应该在左边
                System.out.println("输入的数" + sum + "比随机数大");
            } else {
                //输入的值比随机数小，应该在右边
                System.out.println("输入的数" + sum + "比随机数小");
            }
        }
    }
}
