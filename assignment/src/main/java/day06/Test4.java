package day06;

import java.util.Random;

public class Test4 {
    public static void main(String[] args) {
//        /**
//         * 一个大V直播抽奖，奖品是现金红包，
//         * 分别有{2,588,888,1000,10000}五个奖金。
//         * 请使用代码模拟抽奖，打印出每个奖项，奖项的出现顺序要随机且不重复。
//         * 打印效果如下：（随机顺序，不一定是下面的顺序）
//         */
//        //随机生成0~3之间的四个数
//        Random rand = new Random();
//        int[] arr = {2, 588, 888, 1000, 10000};
//
//        //将随机数对应索引的数打印出来并将对应索引上的数改为0，如果随机数对应的数为0则表示该奖已经被抽走重新抽
//        for (int i = 0; i < arr.length; i++) {
//            int index = rand.nextInt(5);
//            if(arr[index]==0){
//
//            }
//            System.out.print(arr[index] + " ");
//            arr[index] = 0;
//        }
        /**
         * 1. 定义奖金的数组arr。
         * 2. 定义数组brr准备存放已经被抽过的奖金，两个数组长度相同。
         * 3. 定义一个变量index,用户代表数组brr的索引。
         * 4. 定义方法，判断数组中是否存在某数字，存在返回true,不存在返回false。
         * 5. 写一个while循环，如果index<arr.length则说明奖项没有被抽完继续抽取。
         * 6. 在循环中使用随机数产生一个随机索引i。
         * 7. 使用步骤4的方法判断brr数组中是否包含arr[i]奖金。
         * 8. 如果不包含，则打印arr[i]奖金，并且把它放入brr数组中代表已经被抽取过，同时index加一。
         */
        int[] arr = {2, 588, 888, 1000, 10000};
        int[] brr = new int[arr.length];
        int index=0;
        while (index < arr.length) {
            Random rand = new Random();
            int i = rand.nextInt(arr.length );
            if(!getBoolean(brr,arr[i])){
                System.out.print(arr[i]+" ");
                brr[index] = arr[i];
                index++;
            }
            if(index == arr.length){
                break;
            }
        }
    }
    public static boolean getBoolean(int[] arr, int num) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }
}
