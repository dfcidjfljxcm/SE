package day04;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /**
         * 让用户依次录入三个整数，求出三个数中的最小值，并打印到控制台。
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入三个整数");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int temp=a<b?a:b;
        System.out.println(temp < c ? temp : c);
//        System.out.println(Math.min(Math.min(a, b), c));
    }
}
