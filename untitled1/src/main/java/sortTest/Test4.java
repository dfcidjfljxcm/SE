package sortTest;

public class Test4 {
    public static void main(String[] args) {
        //用递归的方法计算 1~100的和
        System.out.println(getSum(100));
    }

    public static int getSum(int num) {
        if (num == 1) {
            return 1;
        }
        int sum = num + getSum(num - 1);
        return sum;
    }
}
