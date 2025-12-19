package MapDome.treeMapTest;

import java.util.*;

public class Test2 {
    public static void main(String[] args) {
//        /**
//         * 键：学生对象
//         * 值：籍贯
//         * 要求：按照学生年龄的升序排列，年龄一样按照姓名的字母排序
//         * 同名同姓视为同一个人
//         */
//        Student s1 = new Student("sz", 21);
//        Student s2 = new Student("ls", 18);
//        Student s3 = new Student("ww", 26);
//        Student s4 = new Student("sz", 21);
//        Student s5 = new Student("sz", 23);
//        TreeMap<Student, String> tree = new TreeMap<>((o1, o2) -> {
//            int flag = o2.getAge() - o1.getAge();
//            if (flag == 0) {
//                return o1.getName().compareTo(o2.getName());
//            }
//            return flag;
//        });
//        tree.put(s1, "北京");
//        tree.put(s2, "上海");
//        tree.put(s3, "广州");
//        tree.put(s4, "杭州");
//        tree.put(s5, "深圳");
//
//        Set<Map.Entry<Student, String>> entries = tree.entrySet();
//        for (Map.Entry<Student, String> entry : entries) {
//            System.out.println(entry.getKey() + " :" + entry.getValue());
//        }

        HashMap<String, Integer> map = new HashMap<>();
//        map.put("abc", 1);
//        map.put("acD", 2);
//        System.out.println(map);

        map.putIfAbsent("a", 1);
        System.out.println(map.putIfAbsent("a", 2));
        System.out.println(map);
    }
}
