package IODome.DomeTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test2 {
    public static void main(String[] args) throws IOException {
        /**
         * 为了保证文件的安全性，就需要对原始文件进行加密，再使用的时候再对其进行解密处理
         * 加密原理：对原始文件中的每一个字节数据进行更改，然后将更改的数据存储到新的文件中
         * 解密原理：读取加密文件之后的文件，按照加密的规则反向操作，变成原始文件
         */
//        //要写入的文件
//        FileInputStream fis = new FileInputStream("E:\\FileTest\\aaa\\a.txt");
//        FileOutputStream fos = new FileOutputStream("E:\\FileTest\\ccc\\a.txt");
//
////        byte[] bytes = new byte[1024];
////        int length;
////        while ((length = fis.read(bytes)) != 0) {
////            fos.write(bytes, 0, length);
////        }
//        int len = fis.read();
//        while ((len = fis.read()) != -1) {
//            fos.write(len ^ 10);
//        }
//        fos.close();
//        fis.close();

        FileInputStream fis1 = new FileInputStream("E:\\FileTest\\ccc\\a.txt");
        FileOutputStream fos1 = new FileOutputStream("E:\\FileTest\\ddd\\a.txt");
        int read;
        while ((read = fis1.read()) != -1) {
            fos1.write(read ^ 10);
        }
        fos1.close();
        fis1.close();
    }
}
