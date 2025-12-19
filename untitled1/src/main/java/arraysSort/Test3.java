package arraysSort;

public class Test3 {
    public static void main(String[] args) {
        /**
         * 猴子吃桃 有一堆桃
         * 第一天，吃了一半后又吃了一个
         * 第二天吃了 剩下一半后有吃了一个
         * 到第十天还没有吃就只剩下了一个
         */
        System.out.println(fun(1));
    }

    public static int fun(int n) {
        if(n<0||n>11){
            return -1;
        }

        if (n == 10) {
            return 1;
        }
        return 2 * (fun(n + 1) + 1);
    }
}