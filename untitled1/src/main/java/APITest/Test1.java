package APITest;

import java.util.ArrayList;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        //键盘录入一些1~100的整数，并添加到集合里面
        //直到集合中数据和超过200为止

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<Integer>();
        while (true) {
            System.out.println("请输入一个整数");
            String numStr = sc.nextLine();
            int num = Integer.parseInt(numStr);
            if (num < 1 || num > 100) {
                System.out.println("输入数据不符合要求，请重新输入");
                continue;
            }
            list.add(num);
            int sum = getSum(list);

            if (sum > 200) {
                System.out.println("输入数据超过200");
                break;
            }
        }
        System.out.println(list);
    }

    public static int getSum(ArrayList<Integer> list) {
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        return sum;
    }
}