import java.util.Random;

public class Test10 {
    public static void main(String[] args) {
//        int[] arr={1,2,3,8,3};
//        int sum=0;
//        for(int i=0;i<arr.length;i++){
//            sum=sum+arr[i];
//        }
//        System.out.println(sum);

//        /**
//         * 需求：定义一个数组，存储1,2,3,4,5,6,7,8,9,10
//         * 遍历数组得到每一个元素，统计数组里面一共有多少个能被3整除的数字
//         */
//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 3 == 0) {
//                sum++;
//            }
//        }
//        System.out.println(sum);

//        /**
//         * 需求：
//         * 定义一个数组，存储1,2,3,4,5,6,7,8,9,10
//         * 遍历数组得到每一个元素。
//         * 要求：
//         * 1，如果是奇数，则将当前数字扩大两倍
//         * 2，如果是偶数，则将当前数字变成二分之一
//         */
//
//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0) {
//                arr[i] = arr[i] / 2;
//            } else {
//                arr[i] = arr[i] * 2;
//            }
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }

//        //需求：求数组中的最大值
//        int[] arr={11,7,8,5,112,95};
//        int temp=arr[0];
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]>temp){
//                temp=arr[i];
//            }
//        }
//        System.out.println(temp);

//        /**
//         * 需求：生成10个1~100之间的随机数存入数组。
//         * 1）求出所有数据的和
//         * 2）求所有数据的平均数
//         * 3）统计有多少个数据比平均值小
//         * 代码示例：
//         */
//        Random rand = new Random();
//        int[] arr = new int[10];
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = rand.nextInt(1, 100);
//        }
//        int sum = 0;
//        int temp = 0;
//        for (int i = 0; i < arr.length; i++) {
//            //求出所有数据的和
//            sum = sum + arr[i];
//        }
//        //求所有数据的平均数
//        double avg = sum / arr.length;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] < avg) {
//                temp++;
//            }
//        }
//        System.out.println("所有数据的和" + sum);
//        System.out.println("数据的平均数" + avg);
//        System.out.println("有" + temp + "个数据比平均值小");

//        /**
//         * 需求：定义一个数组，存入1,2,3,4,5。按照要求交换索引对应的元素。
//         * 交换前：1,2,3,4,5
//         * 交换后：5,2,3,4,1
//         */
//        int[] arr={1,2,3,4,5};
//        for(int i=0;i<arr.length/2;i++){
//            int temp;
//            temp=arr[i];
//            arr[i]=arr[arr.length-i-1];
//            arr[arr.length-i-1]=temp;
//        }
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
        double[] a={10};
        System.out.println(a);
    }
}
