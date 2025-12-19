package sortTest;

public class Test2 {
    public static void main(String[] args) {
        //冒泡排序:相邻的数据两两比较，小的放前面，大的放后面
        /**
         * 1.相邻的元素两两比较，大的放右边，小的放左边
         * 2.第一轮循环结束，最大值已经找到，在数组的最右边
         */
        int[] arr = {15, 48, 9, 47, 2, 11, 6, 8};
        for (int j = 0; j < arr.length; j++) {
            for (int i = 1; i < arr.length - j; i++) {
                if (arr[i - 1] > arr[i]) {
                    int temp = arr[i - 1];
                    arr[i - 1] = arr[i];
                    arr[i] = temp;
                }
            }
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}