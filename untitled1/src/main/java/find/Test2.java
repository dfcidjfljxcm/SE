package find;

public class Test2 {
    public static void main(String[] args) {
//        //二分查找
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int num = binarySearch(arr, 5);
        System.out.println(num);
        System.out.println(arr[num]);
    }

    public static int binarySearch(int[] arr, int target) {
//        int[] arr1 = new int[2];
//        int head = arr[0];
//        int end = arr[arr.length - 1];
//        int mid = (head + end) / 2;
//        while (true) {
//            if (target > arr[mid]) {
//                head = mid + 1;
//                mid = (head + end) / 2;
//            }
//            if (target < arr[mid]) {
//                end = mid - 1;
//                mid = (head + end) / 2;
//            }
//            if (target == arr[mid]) {
//                return true;
//            }
//        }
        int min = 0;
        int max = arr.length - 1;
        while (true) {
            if (min > arr[max]) {
                return -1;
            }
            int mid = (max + min) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] > target) {
                max = mid - 1;
            } else if (arr[mid] < target) {
                min = mid + 1;
            }
        }
    }
}