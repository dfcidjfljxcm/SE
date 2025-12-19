public class Test20 {
    public static void main(String[] args) {
        int[] arr = {8, 4, 1, 9, 5, 11, 4};

//        //选择排序
//        for (int i = 0; i < arr.length; i++) {
//            int p = i;
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[j] < arr[p]) {
//                    p = j;
//                }
//            }
//            int temp = arr[i];
//            arr[i] = arr[p];
//            arr[p] = temp;
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]+" ");
//        }
        int a=32;
        int b=26;
        while (b!=0){
            int temp=a%b;
            a=b;
            b=temp;
        }
        System.out.println(a);
    }
}