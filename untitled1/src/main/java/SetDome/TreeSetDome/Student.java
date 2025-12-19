package SetDome.TreeSetDome;


import java.util.Comparator;


public class Student {
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

////    //实现Comparable 进行比较  自然排序
//    @Override
//    public int compareTo(Student o) {
////        int flag = this.age - o.age; //升序
//        int flag = o.age - this.age; //降序
//        if (flag == 0) {
//            flag = this.name.compareTo(o.name);
//        }
//        return flag;
//    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }


}
