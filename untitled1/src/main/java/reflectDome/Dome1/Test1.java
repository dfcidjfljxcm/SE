package reflectDome.Dome1;

import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws ClassNotFoundException {
        //获取class对象
        //方式一 最常用
//        Class<?> aClass = Class.forName("reflectDome.Dome1.Student");
//        System.out.println(aClass.getName());

        //方式二 当做参数传递
//      String name= String.valueOf(Student.class);
//        System.out.println(name);

        //方式三 当我们已经有了这个类的对象时才能使用
        Student stu = new Student();
        String name = String.valueOf(stu.getClass());
        System.out.println(name);
    }
}
