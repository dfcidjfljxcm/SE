package SetDome.LinkedHashSetDome;

import SetDome.HashSetDome.Student;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class Test {
    public static void main(String[] args) {
        /**
         * 创建一个存储学生对象的集合，存储多个学生对象
         * 使用程序实现控制台遍历该集合
         * 要求：学生对象的成员变量值相同，我们就认为是同一个对象
         */

        LinkedHashSet<Student> linked = new LinkedHashSet<>();
        SetDome.HashSetDome.Student s1 = new SetDome.HashSetDome.Student(1, "abc", 22);
        SetDome.HashSetDome.Student s2 = new SetDome.HashSetDome.Student(2, "abc2h", 22);
        SetDome.HashSetDome.Student s3 = new SetDome.HashSetDome.Student(3, "abcg3", 22);
        SetDome.HashSetDome.Student s4 = new SetDome.HashSetDome.Student(4, "abc45", 22);
        SetDome.HashSetDome.Student s5 = new SetDome.HashSetDome.Student(5, "abc5h", 22);
        SetDome.HashSetDome.Student s6 = new SetDome.HashSetDome.Student(1, "abc", 22);

        System.out.println(linked.add(s1));
        System.out.println(linked.add(s2));
        System.out.println(linked.add(s3));
        System.out.println(linked.add(s4));
        System.out.println(linked.add(s5));
        System.out.println(linked.add(s6));

//        Collections.addAll(set, s1, s2, s3, s4, s5, s6);

        Iterator<SetDome.HashSetDome.Student> iterator = linked.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            System.out.println(student);
        }
    }
}
