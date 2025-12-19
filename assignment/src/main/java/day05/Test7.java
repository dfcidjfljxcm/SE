package day05;

public class Test7 {
    public static void main(String[] args) {
        /**
         * 定义一个数组其中包含多个数字。用自己的方式最终实现，奇数放在数组的左边，偶数放在数组的右边。
         * （可以创建其他数组，不必须在原数组中改变）
         */
        /**1. 定义出原数组arr，其中包含多个数字。
         2. 定义新数组brr，和arr的长度一样。
         3. 定义变量left，初始值是0准备从左边放元素，定义变量right，初始值是arr.length-1准备从右边放元素。
         4. 对原数组arr进行遍历。
         5. 如果元素是奇数，则放在新数组brr的左边，left变量加一。
         6. 如果元素是偶数，则放在新数组brr的右边，right变量减一。
         7. 遍历新数组brr打印最终结果。
         */
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        int[] brr = new int[arr.length];
        int index1 = 0;//奇数
        int index2 = brr.length - 1;//偶数
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                brr[index2] = arr[i];
                index2 = index2 - 1;
            } else {
                brr[index1] = arr[i];
                index1 = index1 + 1;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(brr[i] + " ");
        }
    }
}
