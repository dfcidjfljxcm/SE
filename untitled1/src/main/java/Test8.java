public class Test8 {
    public static void main(String[] args) {
        /**
         * 需求：给定两个整数，被除数和除数（都是正数且不超过int的范围）
         * 将两数相除，要求不使用乘法、除法和%运算符
         * 得到商和余
         */
        int dividend =100;
        int divisor = 11;
        int temp=0;
        while (dividend>=divisor){
            dividend=dividend-divisor;
            temp++;
        }
        System.out.println(dividend);
        System.out.println(temp);
    }
}
