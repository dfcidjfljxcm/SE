package APITest;

import java.util.ArrayList;

public class Test3 {
    public static void main(String[] args) {
        //将十进制转换成字符串形式的二进制表示

        System.out.println(toBinaryString(-127));
    }

    public static String toBinaryString(int num) {
//        //定义一个集合，用来存储余数
//        ArrayList<Integer> list = new ArrayList<>();
////        StringBuilder sb=new StringBuilder();
//
//        //对形参不断取余将余数放放到集合中
//        while (n != 0) {
//            int yv = n % 2;
//            n = n / 2;
//            list.add(yv);
//        }
//        //判断商是否为0，为0就结束取余
//
//        StringBuilder sb = new StringBuilder();
//        for (int i = list.size()-1; i >=0; i--) {
//            sb.append(list.get(i));
//        }
//        return sb.toString();




        if (num == 0) {
            return "0";
        }
        boolean negative = num < 0;
        num = Math.abs(num);
        StringBuffer digits = new StringBuffer();
        while (num > 0) {
            digits.append(num % 2);
            num /= 2;
        }
        StringBuilder stringBuilder=new StringBuilder();
        stringBuilder.insert(0,digits.toString());
        if (negative) {
            digits.append('-');
        }
        return digits.reverse().toString();
    }
}
