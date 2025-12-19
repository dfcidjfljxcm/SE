package IODome.FileDome.Dome1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test4 {
    public static void main(String[] args) throws IOException {
        //读取文件里面的内容并打印出来
        FileInputStream fis = new FileInputStream("E:\\FileTest\\aaa\\vue.mp4");
        FileOutputStream fos = new FileOutputStream("E:\\FileTest\\bbb\\bbb.mp4");
        byte[] bytes = new byte[1024*1024*5];
        int len;
        while ((len = fis.read(bytes)) != -1) {

            fos.write(bytes, 0, len);
        }

        fos.close();
        fis.close();
    }
}
