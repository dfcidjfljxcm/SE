package IODome.FileDome.Dome2;

import java.io.UnsupportedEncodingException;

public class Test1 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        //编码 解码 默认都是 utf-8
        String str = "Hello World;你好世界";
        byte[] bytes = str.getBytes();
        String str2 = new String(bytes);
        System.out.println(str2);

        System.out.println("==========");

        String string = new String(bytes, "GBK");
        System.out.println(string);
        System.out.println("===============");

        byte[] gbks = str.getBytes("GBK");
        String str3 = new String(gbks, "GBK");
        System.out.println(str3);

        System.out.println("===============");
        String str4 = new String(gbks, "UTF-8");
        System.out.println(str4);

    }
}
