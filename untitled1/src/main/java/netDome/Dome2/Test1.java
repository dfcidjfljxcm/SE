package netDome.Dome2;

import java.io.IOException;
import java.net.*;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //UDP 发送数据
        //创建DatagramSocket对象
        //细节：
        //  绑定端口号，以后就是通过这个端口号往外发送
        //空参：所有可用的端口随机一个进行使用
        //有参：指定端口号进行绑定
        DatagramSocket socket = new DatagramSocket();

        //2.打包数据
        String str = "空参：所有可用的端口随机一个进行使用";
        byte[] buf = str.getBytes();
        InetAddress address = InetAddress.getByName("127.0.0.1");
        int port = 8080;
        DatagramPacket packet = new DatagramPacket(buf, buf.length, address, port);

        //3.发送数据
        socket.send(packet);

        //4.释放资源
        socket.close();
    }
}
