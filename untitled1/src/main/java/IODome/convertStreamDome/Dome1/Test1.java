package IODome.convertStreamDome.Dome1;

import java.io.*;
import java.nio.charset.Charset;
import java.util.InputMismatchException;

public class Test1 {
    public static void main(String[] args) throws IOException {
        /**
         * 利用转换流按照指定字符编码读取
         */
//        InputStreamReader isr = new InputStreamReader(new FileInputStream("E:\\FileTest\\aaa\\gbkfile.txt"), "GBK");
//        OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream("E:\\FileTest\\bbb\\gbkfile.txt"), "UTF-8");
//
//        int read;
//        while ((read = isr.read()) != -1) {
//            osw.write(read);
//        }
//        osw.close();
//        isr.close();

        FileReader fr = new FileReader("E:\\FileTest\\aaa\\gbkfile.txt", Charset.forName("GBK"));
        FileWriter fw = new FileWriter("E:\\FileTest\\bbb\\gbkfile.txt", Charset.forName("UTF-8"));

        int read;
        while ((read = fr.read()) != -1) {
            fw.write(read);
        }

        fw.close();
        fr.close();
    }
}
