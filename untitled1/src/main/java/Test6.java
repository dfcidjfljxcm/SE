import java.util.Scanner;

public class Test6 {
    public static void main(String[] args) {
//        //在实际开发中，电影院选座也会使用到if判断。
//        //假设某影院售卖了100张票，票的序号为1~100。
//        //其中奇数票号坐左侧，偶数票号坐右侧。
//        //键盘录入一个整数表示电影票的票号。
//        Scanner sc = new Scanner(System.in);
//        while (true) {
//            System.out.println("请输入一个票号");
//            int number = sc.nextInt();
//            if (number <= 100) {
//                //根据不同情况，给出不同的提示：
//                if (number % 2 == 0) {
//                    //如果票号为偶数，那么打印坐右边。
//                    System.out.println("坐右边");
//                } else {
//                    //如果票号为奇数，那么打印坐左边。
//                    System.out.println("坐左边");
//                }
//                break;
//            } else {
//                System.out.println("请重新输入");
//            }
//        }
//        System.out.println("请输入一个票号");
//        int number = sc.nextInt();
//        if (number <= 100) {
//            //根据不同情况，给出不同的提示：
//            if (number % 2 == 0) {
//                //如果票号为偶数，那么打印坐右边。
//                System.out.println("坐右边");
//            } else {
//                //如果票号为奇数，那么打印坐左边。
//                System.out.println("坐左边");
//            }
//        } else {
//            System.out.println("请重新输入");
//        }
        //需求：
        //小明快要期末考试了，小明爸爸对他说，会根据他不同的考试成绩，送他不同的礼物，
        //假如你可以控制小明的得分，请用程序实现小明到底该获得什么样的礼物，并在控制台输出。
        //分析：
        //①小明的考试成绩未知，可以使用键盘录入的方式获取值
        //②由于奖励种类较多，属于多种判断，采用if...else...if格式实现
        //③为每种判断设置对应的条件
        //④为每种判断设置对应的奖励
        //95~100 自行车一辆
        //90~94   游乐场玩一天
        //80 ~ 89 变形金刚一个
        //80 以下  胖揍一顿
//        Scanner sc = new Scanner(System.in);
//        double performance = sc.nextDouble();
//        if (performance >= 0 && performance <= 100) {
//            if (performance >= 95) {
//                System.out.println("自行车一辆");
//            } else if (performance >= 90) {
//                System.out.println("游乐场玩一天");
//            } else if (performance >= 80) {
//                System.out.println("变形金刚一个");
//            } else {
//                System.out.println("胖揍一顿");
//            }
//        } else {
//            System.out.println("成绩不合法，请重新输入");
//        }
        //需求：
        //键盘录入两个数字，表示一个范围。
        //统计这个范围中。
        //既能被3整除，又能被5整除数字有多少个？
//        Scanner sc = new Scanner(System.in);
//        System.out.println("输入两个整数");
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        int temp = 0;
//        if (a <= b) {
//            for (int i = a; i <= b; i++) {
//                int c1 = i % 3;
//                int c2 = i % 5;
//                if (c1 == 0 && c2 == 0) {
//                    temp++;
//                    System.out.println(i);
//                }
//            }
//        }else {
//            for (int i = b; i <= a; i++) {
//                int c1 = i % 3;
//                int c2 = i % 5;
//                if (c1 == 0 && c2 == 0) {
//                    temp++;
//                    System.out.println(i);
//                }
//            }
//        }
//        System.out.println("既能被3整除，又能被5整除数字有" + temp + "个");

        //回文数
        int x = 123321;
        System.out.println(isPalindrome(x));

    }

    public static boolean isPalindrome(int x) {
        int temp = x;
        int num = 0;
        while (temp != 0) {
            int ge = temp % 10;
            temp = temp / 10;
            num = num * 10 + ge;
        }
        if (num == x) {
            return true;
        } else {
            return false;
        }
    }
}
