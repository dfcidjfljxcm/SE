package sortTest;

public class Test1 {
    public static void main(String[] args) {
        //选择排序
        int[] arr = {15, 48, 9, 47, 2, 11, 6, 8};
        printArray(arr);
        for (int i = 0; i < arr.length - 1; i++) {
//            int num = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
            printArray(arr);
        }

    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length - 1) {
                System.out.print(arr[i] + " ");
            } else {
                System.out.println(arr[i]);
            }
        }
    }
}