package IODome.FileDome.Dome1;

import java.io.FileInputStream;

public class Test2 {
    public static void main(String[] args) throws Exception {
        /**
         * 书写步骤：
         * 1.创建字节输入流对象
         * 2.读数据
         * 3.释放资源
         */
        FileInputStream fis = new FileInputStream("E:\\FileTest\\s.txt");
//        byte[] bytes = fis.readAllBytes();
//        System.out.println(Arrays.toString(bytes));
//        //将数组转变成字符串
//        String str = new String();
//        for (byte aByte : bytes) {
//            char c = (char) aByte;
//            str = str + c;
//        }

//        System.out.println(str);

        int b;
        while ((b = fis.read()) != -1) {
            System.out.print((char) b);
        }
        fis.close();
    }
}