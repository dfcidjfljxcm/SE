package SetDome.HashSetDome;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class Test {
    public static void main(String[] args) {
        /**
         * 创建一个存储学生对象的集合，存储多个学生对象
         * 使用程序实现控制台遍历该集合
         * 要求：学生对象的成员变量值相同，我们就认为是同一个对象
         */

        HashSet<Student> set = new HashSet<>();
        Student s1 = new Student(1, "abc", 22);
        Student s2 = new Student(2, "abc2h", 22);
        Student s3 = new Student(3, "abcg3", 22);
        Student s4 = new Student(4, "abc45", 22);
        Student s5 = new Student(5, "abc5h", 22);
        Student s6 = new Student(1, "abc", 22);

        System.out.println(set.add(s1));
        System.out.println(set.add(s2));
        System.out.println(set.add(s3));
        System.out.println(set.add(s4));
        System.out.println(set.add(s5));
        System.out.println(set.add(s6));

//        Collections.addAll(set, s1, s2, s3, s4, s5, s6);

        Iterator<Student> iterator = set.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            System.out.println(student);
        }
    }
}
