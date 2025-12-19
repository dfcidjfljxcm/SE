package netDome.Dome3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //接收数据 UDP
        //因为接收端不知道发送端什么时候停止发送，姑采用死循环接收

        DatagramSocket ds = new DatagramSocket(10086);

        byte[] buf = new byte[1024];
        DatagramPacket dp = new DatagramPacket(buf, buf.length);
        //接收数据

        while (true) {
            ds.receive(dp);
            byte[] data = dp.getData();
            int length = dp.getLength();

            String str = new String(data, 0, length);
            System.out.println(str);

        }
    }
}
