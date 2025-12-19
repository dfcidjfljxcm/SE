public class Test19 {
    public static void main(String[] args) {
        //冒泡排序
        int[] num = {5, 8, 4, 1, 9, 3, 7, 5};
        for (int i = num.length - 1; i >= 0; i--) {
            for (int j = 0; j < i; j++) {
                if (num[j] > num[j + 1]) {
                    int temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }

    }
}
