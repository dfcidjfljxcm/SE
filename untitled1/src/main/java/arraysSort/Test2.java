package arraysSort;

import java.util.Arrays;

public class Test2 {
    public static void main(String[] args) {
        //斐波那契数列  从第三项开始，是前两项的和

//        int[] arr = new int[12];
//        arr[0] = 1;
//        arr[1] = 1;
//
//        for (int i = 2; i < arr.length; i++) {
//            arr[i] = arr[i - 1] + arr[i - 2];
//        }
//
//        System.out.println(Arrays.toString(arr));
        System.out.println(fn(12));
    }

    public static int fn(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1 || n == 2) {
            return 1;
        }
        return fn(n - 1) + fn(n - 2);
    }
}