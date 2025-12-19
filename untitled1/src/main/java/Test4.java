import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
//        //需求：键盘录入一个三位数，将其拆分为个位、十位、百位后，打印在控制台
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入一个三位数整数");
//        int a = sc.nextInt();
//        //取个位
//        int ge = a % 10;
//        //取十位
//        int shi = a % 100 / 10;
//        //取百位
//        int b = a / 100;
//        System.out.println(ge + " " + shi + " " + b);
//        byte num1=1;
//        byte num2=2;
//        short num3=3;
//        char num4='a';
//        int num5=num1+num2+num3+num4;
//
//        System.out.println("jjj"+num5);
//        System.out.println();
//        int a = 1;
//        int b = 2;
//        System.out.println(a>b?a:b);
//        System.out.println(Math.max(a, b));
//        Scanner sc = new Scanner(System.in);
//        //需求：tiger
//        //动物园里有两只老虎，两只老虎的体重分别为通过键盘录入获得，
//        System.out.println("请输入两只老虎的体重");
//        int tiger1 = sc.nextInt();
//        int tiger2 = sc.nextInt();
//        //请用程序实现判断两只老虎的体重是否相同。
//        boolean a = tiger2 == tiger1;
//        System.out.println(a);

        //需求： monk
        //一座寺庙里住着三个和尚，已知他们的身高分别为150cm、210cm、165cm。
        //请用程序实现获取这三个和尚的最高身高。
        int monkLength1 = 150;
        int monkLength2 = 210;
        int monkLength3 = 165;
//        int lengthMax = Math.max(Math.max(monkLength1, monkLength2), monkLength3);
        int aMax=monkLength1>monkLength2?monkLength1:monkLength2;
        int lengthMax=aMax>monkLength3?aMax:monkLength3;
        System.out.println(lengthMax);
    }
}
