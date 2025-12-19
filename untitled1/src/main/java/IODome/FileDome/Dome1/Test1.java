package IODome.FileDome.Dome1;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class Test1 {
    public static void main(String[] args) throws IOException {
        /**
         * 1.创建字节输出流对象
         * 2.写数据
         * 3.释放资源
         */
        FileOutputStream fos = new FileOutputStream("E:\\FileTest\\s.txt", true);
//        fos.write(97);
//        fos.close();

        //创建一个字符串
        String str1 = "public static void main(String[] args) throws IOException";
        byte[] arr = str1.getBytes();
        fos.write(arr);
        String str2 = "\r";
        byte[] arr2 = str2.getBytes();
        fos.write(arr2);
        fos.write(arr);
        fos.close();
        System.out.println(Arrays.toString(arr));
    }
}
