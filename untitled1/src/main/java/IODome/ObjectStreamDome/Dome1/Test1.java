package IODome.ObjectStreamDome.Dome1;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class Test1 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        /**
         * 序列化流/对象操作输出流，把一个对象写到本地文本中
         */
        Student stu1 = new Student("张三", 22);
        Student stu2 = new Student("李四", 27);
        Student stu3 = new Student("王五", 25);
        Student stu4 = new Student("赵六", 20);
        Student stu5 = new Student("王麻子", 18);

        ArrayList<Student> stuList = new ArrayList<>();
        Collections.addAll(stuList, stu1, stu2, stu3, stu4, stu5);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("E:\\FileTest\\ccc\\a.txt", true));
        oos.writeObject(stuList);
        oos.close();
    }
}