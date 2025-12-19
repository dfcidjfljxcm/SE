package IODome.FileWriterDome;

import java.io.FileWriter;
import java.io.IOException;

public class Test {
    public static void main(String[] args) throws IOException {
        //FileWriter 字符输出流
        FileWriter fw = new FileWriter("E:\\FileTest\\bbb.txt");
        //写入数据
//        fw.write("今天是2025年12月2日 星期二");
//        fw.write("明天是星期三");
//        fw.write(97);
        char[] chars = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h'};
        fw.write(chars, (chars.length - 5), 3);
//        fw.write("今天是2025年12月2日 星期二", 0, 3);
        fw.close();
    }
}
