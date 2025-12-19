package IODome.ObjectStreamDome.Dome1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Test2 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("E:\\FileTest\\ccc\\a.txt"));
        ArrayList<Student> stu = (ArrayList) ois.readObject();
        for (Student student : stu) {
            System.out.println(student.getName() + ":" + student.getAge());
        }
        ois.close();
    }
}
