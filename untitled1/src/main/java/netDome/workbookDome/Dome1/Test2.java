package netDome.workbookDome.Dome1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //服务端：接收多次接收数据，并打印
        ServerSocket ss = new ServerSocket(10086);

        //实现方法
        Socket socket = ss.accept();
        InputStreamReader isr = new InputStreamReader(socket.getInputStream());
        BufferedReader br = new BufferedReader(isr);
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

//        while ((read = isr.read(buf, 0, buf.length)) != -1) {
//            System.out.println(new String(buf, 0, read));
//        }
    }
}