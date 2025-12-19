package functionDome;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Function;

public class Test2 {
    public static void main(String[] args) {
        /**
         * 创建集合添加学生对象，学生对象属性：name,age
         * 只获取姓名并放到数组当中（使用方法引用完成）
         */
        ArrayList<Student> list = new ArrayList<>();
        Student s1 = new Student("周芷若", 14);
        Student s2 = new Student("赵敏", 13);
        Student s3 = new Student("林青霞", 28);
        Student s4 = new Student("林黛玉", 18);
        Student s5 = new Student("王五", 24);
        Student s6 = new Student("林赵六", 26);
        Collections.addAll(list, s1, s2, s3, s4, s5, s6);


        String[] str = list.stream().map(Student::getName).toArray(String[]::new);
        System.out.println(Arrays.toString(str));

//        String[] array = list.stream().map(new Function<Student, String>() {
//            @Override
//            public String apply(Student student) {
//                return student.getName();
//            }
//        }).toArray(String[]::new);
//        System.out.println(Arrays.toString(array));
    }
}