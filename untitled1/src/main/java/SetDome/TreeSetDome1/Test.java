package SetDome.TreeSetDome1;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

public class Test {
    public static void main(String[] args) {
        /**
         * 属性：姓名、年龄、语文成绩、数学成绩、英语成绩
         * 要求：
         * 按照总分进行排序输出到控制台
         * 总分一样按照语文成绩排
         * 语文一样，按照数学成绩排
         * 数学一样，按照英语成绩排
         * 如果英语成绩一样按照年龄排
         * 如果年龄一样按照姓名的字母顺序排
         * 如果都一样，认为是同一个学生
         */
        TreeSet<Student> treeSet = new TreeSet<>();
        Student s1 = new Student("zs", 22, 100, 100, 100);
        Student s2 = new Student("zs", 24, 100, 100, 100);
        Student s3 = new Student("ls", 24, 100, 100, 100);
        Student s4 = new Student("ls", 24, 101, 100, 99);
        Student s5 = new Student("ls", 24, 100, 101, 99);
        Student s6 = new Student("ww", 26, 54, 101, 99);
        Student s7 = new Student("qq", 27, 60, 100, 140);
        Collections.addAll(treeSet, s1, s2, s3, s4, s5, s6, s7);

        //遍历集合 打印基本信息并打印学生的总分
        Iterator<Student> iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            System.out.println(student);
            System.out.println(student.getChinese() + student.getMath() + student.getEnglish());
        }
    }
}