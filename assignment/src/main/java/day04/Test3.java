package day04;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        /**
         * 某银行推出了整存整取定期储蓄业务，其存期分为一年、两年、三年、五年，到期凭存单支取本息。存款年利率表如下：
         *	存期		年利率（%）
         *	一年		2.25
         *	两年		2.7
         *	三年		3.25
         *	五年		3.6
         * 请存入一定金额（1000起存），存一定年限（四选一），计算到期后得到的本息总额。
         * 提示：
         *	存入金额和存入年限均由键盘录入
         * 本息计算方式：本金+本金×年利率×年限
         */
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入存款金额和存款年限");
            double money = sc.nextDouble();
            int year = sc.nextInt();
            if (money < 1000) {
                System.out.println("存入金额小于1000，不支持该服务");
            } else {
                switch (year) {
                    case 1:
                        System.out.println("到期本息为" + (money + year * money * 0.0225));
                        break;
                    case 2:
                        System.out.println("到期本息为" + (money + year * money * 0.027));
                        break;
                    case 3:
                        System.out.println("到期本息为" + (money + year * money * 0.0325));
                        break;
                    case 5:
                        System.out.println("到期本息为" + (money + year * money * 0.036));
                        break;
                    default:
                        System.out.println("输入年限不在1 2 3 5之间");
                }
                break;
            }
        }
    }
}
