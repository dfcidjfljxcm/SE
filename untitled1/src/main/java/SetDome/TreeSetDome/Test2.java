package SetDome.TreeSetDome;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.function.Consumer;

public class Test2 {
    public static void main(String[] args) {
//        TreeSet<Student> treeSet = new TreeSet<>();

        TreeSet<Student> treeSet = new TreeSet<>((o1, o2) -> {
            int flag = o1.getAge() - o2.getAge();
            if (flag == 0) {
                return o1.getName().compareTo(o2.getName());
            }
            return flag;
        });
        Student student1 = new Student("zs", 33);
        Student student2 = new Student("ls", 33);
        Student student3 = new Student("ww", 37);
        Student student4 = new Student("zl", 23);
        Student student5 = new Student("zs", 32);
        Student student6 = new Student("zs", 33);

        System.out.println(treeSet.add(student1));
        System.out.println(treeSet.add(student2));
        System.out.println(treeSet.add(student3));
        System.out.println(treeSet.add(student4));
        System.out.println(treeSet.add(student5));
        System.out.println(treeSet.add(student6));

//        System.out.println(treeSet);
//        treeSet.forEach(new Consumer<Student>() {
//            @Override
//            public void accept(Student student) {
//                System.out.println(student);
//            }
//        });


        Iterator<Student> iterator = treeSet.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
