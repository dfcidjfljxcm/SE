package day05;

import java.util.Scanner;

public class Test6 {
    public static void main(String[] args) {
        /**
         * 有一个数组，其中有十个元素从小到大依次排列 {12,14,23,45,66,68,70,77,90,91}。
         * 再通过键盘录入一个整数数字。
         * 要求：把数字放入数组序列中，生成一个新的数组，并且数组的元素依旧是从小到大排列的。执行效果如下：
         * 请输入一个整数数字：
         * 50
         * 生成的新数组是：12 14 23 45 50 66 68 70 77 90 91
         */


        int[] arr = {12, 14, 23, 45, 66, 68, 70, 77, 90, 91};
        int[] brr = new int[arr.length+1];
        System.out.println("请输入一个整数");
        Scanner sc = new Scanner(System.in);
        int sun = sc.nextInt();
        int indenx=0;
//        //方法一
//        //创建一个新数组给数组newLength=length+1;,把原来的数拷贝过来
//        int[] newArr = new int[arr.length + 1];
//        for (int i = 0; i < arr.length; i++) {
//            newArr[i] = arr[i];
//        }
//        for (int i = newArr.length - 1; i >= 0; i--) {
//            //让输入的整数从后面开始比较
//            if (a >= newArr[i - 1]) {
//                newArr[i] = a;
//                //继续与前面的进行比较，直到大于前面的那个数就插入并停止比较
//                break;
//            } else {
//                //比当前的数小当前数往后移一位
//                newArr[i] = newArr[i - 1];
//            }
//        }
//        //让输入的整数从后面开始比较
//        //比当前的数小当前数往后移一位
//        //继续与前面的进行比较，直到大于前面的那个数就插入并停止比较
//        for (int i = 0; i < newArr.length; i++) {
//            System.out.print(newArr[i] + " ");
//        }
        //方法二
        /**
         * 1. 定义原数组arr，和一个比原数组长度大1的新数组brr。
         * 2. 通过键盘录入的方式输入变量num的值。
         * 3. 定义变量index用于记录num存放的索引位置。
         * 4. 遍历数组，小于或等于num的元素直接存放到原来的位置，大于num的元素往后移动一个位置。
         * 5. 存放结束之后，中间会空出一个位置,在遍历时用index记录这个位置。把num放在这个索引处。
         * 6. 最终遍历新数组打印结果。
         */
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<sun){
                brr[i] = arr[i];
            }else {
                indenx=i;
                break;
            }
        }
        brr[indenx]=sun;
        for (int i=indenx+1;i<brr.length;i++){
            brr[i]=arr[i-1];
        }
        System.out.println("indenx "+indenx);
        for (int i = 0; i < brr.length; i++) {
            System.out.print(brr[i]+" ");
        }
    }
}
