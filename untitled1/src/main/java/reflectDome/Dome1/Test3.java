package reflectDome.Dome1;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;

public class Test3 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException {
        //通过反射获取成员变量
        Class<?> studentClass = Class.forName("reflectDome.Dome1.Student");
        //  Field

        //获取公共的成员变量
//        Field[] fields = studentClass.getFields();
//        for (Field field : fields) {
//            System.out.println(field);
//        }

        //获取所有成员变量
//        Field[] declaredFields = studentClass.getDeclaredFields();
//        for (Field field : declaredFields) {
//            System.out.println(field);
//        }

//        Field name = studentClass.getDeclaredField("name");
//        System.out.println(name);

//        Field sex = studentClass.getDeclaredField("sex");
//        System.out.println(sex);

        Field name = studentClass.getDeclaredField("name");
        System.out.println(name);
    }
}
