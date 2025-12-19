package IODome.convertStreamDome.Dome1;

import java.io.*;

public class Test2 {
    public static void main(String[] args) throws IOException {
        /**
         * 利用字节流获取文件中的数据，每次读一整行，而且不能出现乱码
         * 1.字节流在读取中文的时候，是会出现乱码的，但是字符流能搞定
         * 2.字节流里面是没有读一整行的方法的，只有字符缓冲流才能搞定
         */
        FileInputStream fis = new FileInputStream("E:\\FileTest\\bbb\\gbkfile.txt");
        InputStreamReader isr = new InputStreamReader(fis);
        BufferedReader br = new BufferedReader(isr);
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
    }
}
