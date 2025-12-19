package sortTest;

public class Test3 {
    public static void main(String[] args) {
        //插入排序
        //将0索引的元素到N索引的元素看做是有序的，把N+1索引的元素到最后一个当成是无序的
        //遍历无序的数据，将遍历到元素插入有序序列中适当的位置，如遇到相同的数据，插入后面
        int[] arr = {15, 48, 9, 47, 2, 11, 6, 8};

        int startIndex = -1;

        //找到有序的元素索引
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > arr[i + 1]) {
                startIndex = i + 1;//无序索引的起点
                break;
            }
        }
        for (int i = startIndex; i < arr.length; i++) {
            int j = i;
            while (j > 0 && arr[j] < arr[j - 1]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;
                j--;
            }
        }
        printArray(arr);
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