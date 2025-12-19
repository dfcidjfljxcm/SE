package sortTest;

public class Test5 {
    public static void main(String[] args) {
        //阶乘 factorial
        //求5的阶乘
        System.out.println(factorial(6));
    }

    public static int factorial(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}