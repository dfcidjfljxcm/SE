import java.util.ArrayList;

public class Test21 {
    public static void main(String[] args) {
        /**
         *自幂数，一个n位自然数等于自身各个数位上数字的n次幂之和
         *举例1：三位数  1^3 + 5^3 + 3^3 = 153
         *举例2：四位数  1^4 + 6^4 + 3^4 + 4^3 = 1634
         *如果自幂数是：
         *一位自幂数，也叫做：独身数
         *三位自幂数：水仙花数  四位自幂数：四叶玫瑰数
         *五位自幂数：五角星数  六位自幂数：六合数
         *七位自幂数：北斗七星数  八位自幂数：八仙数
         *九位自幂数：九九重阳数  十位自幂数：十全十美数
         * 要求1：统计一共有多少个水仙花数。
         */
        ArrayList<Integer> arr = new ArrayList<>();
        int count = 0;
        for (int i = 100000; i < 1000000; i++) {
            int ge = i % 10;
            int shi = i / 10 % 10;
            int bai = i / 100 % 10;
            int q = i / 1000 % 10;
            int w = i / 10000 % 10;
            int shiw=i/100000%10;
//            double num = Math.pow(ge, 4) + Math.pow(shi, 4)
//                    + Math.pow(bai, 4) + Math.pow(q, 4);
//            double num = Math.pow(ge, 5) + Math.pow(shi, 5) + Math.pow(bai, 5) + Math.pow(q, 5) + Math.pow(w, 5);
            double num = Math.pow(ge, 6) + Math.pow(shi, 6) + Math.pow(bai, 6) + Math.pow(q, 6) + Math.pow(w, 6)+Math.pow(shiw, 6);
            if (num == i) {
                count++;
                arr.add(i);
            }
        }
        for (int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();
        System.out.println(count);
    }
}