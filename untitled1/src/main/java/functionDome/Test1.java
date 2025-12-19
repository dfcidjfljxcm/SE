package functionDome;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


public class Test1 {
    public static void main(String[] args) {
        /**练习一：集合中存储一些字符串的数据，比如：张三,23.
         * 收集到Student类型的数组当中（使用方法引用完成）
         */

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "周芷若,14", "赵敏,13", "林青霞,28", "林黛玉,18", "王五,24", "林赵六,26");
        Student[] array = list.stream().map(Student::new).
                toArray(Student[]::new);
        System.out.println(Arrays.asList(array));






    }
}
