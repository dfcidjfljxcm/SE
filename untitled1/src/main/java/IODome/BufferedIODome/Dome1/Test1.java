package IODome.BufferedIODome.Dome1;

import java.io.*;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //字节缓冲流
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("E:\\FileTest\\aaa\\a.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("E:\\FileTest\\bbb\\a.txt"));

        int len;
        while ((len = bis.read()) != -1) {
            bos.write(len);
        }

        bos.close();
        bis.close();
    }
}