package netDome.workbookDome.Dome1;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //客户端：多次发送数据
        //服务端：接收多次接收数据，并打印
        Socket socket = new Socket("127.0.0.1", 10086);

        //发送数据
        OutputStream os = socket.getOutputStream();
        Scanner sc = new Scanner(System.in);

        PrintWriter pw = new PrintWriter(new OutputStreamWriter
                (os, StandardCharsets.UTF_8), true);

        while (true) {
            System.out.print("请输入发送数据：");
            String str = sc.next();
            if (str.equals("exit")) {
                break;
            }
//            byte[] bytes = str.getBytes();
//            os.write(bytes, 0, bytes.length);
//            os.flush();
            pw.println(str);
        }
        os.close();
    }
}
