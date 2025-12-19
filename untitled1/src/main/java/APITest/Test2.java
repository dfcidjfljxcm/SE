package APITest;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        //实现parseInt方法的效果，将字符串形式的数据转成整数
        //要求：字符串中只能是数字不能有其他字符 最少一位，最多10位 0不能开头
        String str = "12345678";
//        while (true) {
//            System.out.println("请输入一个数字类型的字符串");
//            str = sc.nextLine();
//            char[] ch = str.toCharArray();
//            if (ch.length < 1 || ch.length > 10) {
//                System.out.println("输入数字长度不符合要求");
//            } else if (ch[0] == 48) {
//                System.out.println("0不能出现在开头");
//            } else {
//                for (int i = 0; i < ch.length; i++) {
//                    if (ch[i] < 48 || ch[i] > 57) {
//                        System.out.println("输入的字符串中有其他形式的字符，不能进行转换");
//                        break;
//                    }
//                }
//                break;
//            }
//        }
//        System.out.println("字符串转换为整数:" + getStrToInt(str));
        int sum = 0;
        if (!str.matches("[1-9]\\d{0,9}")) {
            System.out.println("数据格式有误");
        } else {
            for (int i = 0; i < str.length(); i++) {
                int ch = str.charAt(i) - '0';
                sum = sum * 10 + ch;
            }
        }
        System.out.println("字符串转换为整数:" + sum);
    }
}