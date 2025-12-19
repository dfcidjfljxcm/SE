package ArrayListDome;

import java.util.ArrayList;

public class ArrayListTest1 {
    public static void main(String[] args) {
        //需求：定义一个集合，添加一些学生对象，并进行遍历
        //学生类的属性为：姓名、年龄
        ArrayList<Student> list = new ArrayList<>();
        Student student1 = new Student(21, "张三");
        Student student2 = new Student(22, "李四");
        Student student3 = new Student(23, "王五");
        list.add(student1);
        list.add(student2);
        list.add(student3);
        System.out.println(list);
    }
}