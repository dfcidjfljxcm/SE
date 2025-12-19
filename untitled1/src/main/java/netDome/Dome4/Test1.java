package netDome.Dome4;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //tcp协议
        //客户端 发送数据
        Socket socket = new Socket("127.0.0.1", 10086);
        OutputStream outputStream = socket.getOutputStream();

        String str = "你好啊";
        byte[] bytes = str.getBytes();
        outputStream.write(bytes, 0, bytes.length);

        outputStream.close();
        socket.close();
    }
}