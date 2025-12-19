package netDome.Dome3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //发送数据 UDP
        //数据来自于键盘录入，直到输入的数据是886，发送数据结束
        DatagramSocket ds = new DatagramSocket();
        Scanner sc = new Scanner(System.in);
        InetAddress address = InetAddress.getByName("127.0.0.1");

        //发送的端口号
        int port = 10086;

        while (true) {
            String str = sc.next();
            if (str.equals("886")) {
                break;
            }
            byte[] buf = str.getBytes();
            DatagramPacket dp = new DatagramPacket(buf, buf.length, address, port);
            ds.send(dp);
        }

        ds.close();
    }
}
