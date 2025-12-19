package find;

public class Test1 {
    public static void main(String[] args) {
        //普通查找
        int[] arr = {4, 8, 1, 22, 5, 11, 9, 4, 3};
        int target = 9;
        System.out.println(getBooleanNum(arr, target));
        System.out.println(getBooleanNum(arr,0));
    }

    public static boolean getBooleanNum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }
}
