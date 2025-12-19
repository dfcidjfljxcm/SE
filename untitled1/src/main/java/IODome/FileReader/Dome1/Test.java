package IODome.FileReader.Dome1;

import java.io.FileReader;
import java.io.IOException;

public class Test {
    public static void main(String[] args) throws IOException {
        //创建字符输入流
        FileReader fileReader = new FileReader("E:\\FileTest\\s.txt");
        //读取数据
        int read;
        while ((read = fileReader.read()) != -1) {
            System.out.println((char) read);
        }

        //释放资源
        fileReader.close();

    }
}
