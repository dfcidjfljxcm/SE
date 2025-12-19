package arraysSort.Test1;

import java.util.Arrays;
import java.util.Comparator;

public class Test1 {
    public static void main(String[] args) {
        /**
         * 定义数组并存储一些女朋友对象，利用Arrays中的sort方法进行排序
         * 要求1：属性 姓名、年龄、身高
         * 要求2：按照年龄的大小进行排序，年龄一样，按照身高排序，身高一样按照姓名的字母进行排序
         * (名字中不要有中文或者特殊字符，会涉及到后面的知识)
         */
        Girlfriend gf1 = new Girlfriend("zs", 23, 165);
        Girlfriend gf2 = new Girlfriend("ls", 25, 167);
        Girlfriend gf3 = new Girlfriend("ww", 25, 167);
        Girlfriend gf4 = new Girlfriend("zl", 28, 165);
        Girlfriend g5 = new Girlfriend("mz", 23, 165);
        Girlfriend g6 = new Girlfriend("mw", 23, 165);

        Girlfriend[] arr = {gf1, gf2, gf3, gf4, g5, g6};

        Arrays.sort(arr, new Comparator<Girlfriend>() {
            @Override
            public int compare(Girlfriend o1, Girlfriend o2) {
                //按照年龄的大小进行排序，年龄一样，按照身高排序，身高一样按照姓名的字母进行排序
                double temp = o1.getAge() - o2.getAge();
                temp = temp == 0 ? o1.getHeight() - o2.getHeight() : temp;
                temp = temp == 0 ? o1.getName().compareTo(o2.getName()) : temp;

                if (temp > 0) {
                    return 1;
                } else if (temp < 0) {
                    return -1;
                } else {
                    return 0;
                }
            }
        });

        //打印数组
        System.out.println(Arrays.toString(arr));
    }
}
