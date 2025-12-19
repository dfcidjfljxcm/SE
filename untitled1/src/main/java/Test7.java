public class Test7 {
    public static void main(String[] args) {
        //回文数
        //给你一个整数 x ，如果 x 是一个回文整数，返回 true ；否则，返回 false 。
        //回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数
        int x = 123321;
        System.out.println(isPalindrome(x));
    }

    public static boolean isPalindrome(int x) {
        int temp = x;
        int num = 0;
        while (temp != 0) {
            int ge = temp % 10;
            temp = temp / 10;
            num = num * 10 + ge;
        }
        if (num == x) {
            return true;
        } else {
            return false;
        }
    }
}
