package IODome.FileDome.Dome1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test3 {
    public static void main(String[] args) throws IOException {
        long bl = System.currentTimeMillis();
        FileInputStream fis = new FileInputStream("E:\\FileTest\\s.txt");
        FileOutputStream fos = new FileOutputStream("E:\\FileTest\\sCopy.txt", true);


        //读文件
        byte[] bytes = fis.readAllBytes();
        //写文件
        fos.write(bytes);

        fos.close();
        fis.close();
        long endL = System.currentTimeMillis();

        System.out.println(endL - bl);

    }
}