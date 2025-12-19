package day05;

public class Test2 {
    public static void main(String[] args) {
        /**
         * 现有一个小数数组{12.9, 53.54, 75.0, 99.1, 3.14}。请编写代码，找出数组中的最小值并打印。
         */
        double[] arr={12.9, 53.54, 75.0, 99.1, 3.14};
        double temp=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>temp){
                temp=arr[i];
            }
        }
        System.out.println(temp);
    }
}
