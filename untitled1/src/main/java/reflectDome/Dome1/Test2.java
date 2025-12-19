package reflectDome.Dome1;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Test2 {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        //通过获取的class对象获取构造方法 字段 成员方法
        Class<Student> studentClass = Student.class;

        //返回所有公共方法对象的数组
//        Constructor<?>[] constructors = studentClass.getConstructors();
//        for (Constructor<?> constructor : constructors) {
//            System.out.println(constructor);
//        }

        //返回所有构造方法对象的数组
//        Constructor<?>[] declaredConstructors = studentClass.getDeclaredConstructors();
//        for (Constructor<?> declaredConstructor : declaredConstructors) {
//            System.out.println(declaredConstructor);
//        }

//        Constructor<Student> constructor = studentClass.getConstructor();
//        System.out.println(constructor);
        Constructor<Student> constructor = studentClass.getConstructor(String.class, int.class);
        constructor.setAccessible(true);
        Student student = constructor.newInstance("小红",22);
        System.out.println(student);


//        System.out.println(constructor);
    }
}
