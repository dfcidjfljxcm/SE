package MapDome.Test2;

import java.util.HashMap;

public class Test {
    public static void main(String[] args) {
        /**
         * 创建一个HashMap集合，键是学生对象（Student）、值是籍贯（String）
         * 存储三个键值对象，并遍历
         * 要求：同姓名、同年龄认为是同一个学生
         */

        HashMap<Student, String> map = new HashMap<>();
        Student s1 = new Student("zs", 21);
        Student s2 = new Student("ls", 23);
        Student s3 = new Student("zs", 21);
        Student s4 = new Student("ww", 25);

        map.put(s1, "bj");
        map.put(s2, "sh");
        map.put(s3, "sz");
        map.put(s4, "hz");

        //遍历
        //方式一 键找值
//        Set<Student> students = map.keySet();
//        for (Student student : students) {
//            System.out.println(student + " 籍贯" + map.get(student));
//        }

        //方式二键值对
//        Set<Map.Entry<Student, String>> entries = map.entrySet();
//        for (Map.Entry<Student, String> entry : entries) {
//            System.out.println(entry.getKey() + " 籍贯:" + entry.getValue());
//        }

        //方式三Lambda表达式
        map.forEach((student, s) -> System.out.println(student + " 籍贯" + s));
    }
}