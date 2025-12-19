package netDome.Dome2;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //UDP 接收数据
        //在接收的时候，一定要绑定端口
        //而且绑定的端口一定要跟发送的端口保持一致
        DatagramSocket ds = new DatagramSocket(8080);

        //2.接收数据
        byte[] buf = new byte[1024];
        DatagramPacket dp = new DatagramPacket(buf, buf.length);

        //该方法是阻塞的
        //程序执行到这一步的时候，会在这里等待发送的数据
        ds.receive(dp);

        //3.解析数据包

        byte[] data = dp.getData();

        int length = dp.getLength();
        InetAddress address = dp.getAddress();
        int port = dp.getPort();

        System.out.println("接收数据" + new String(data,0, length));
        System.out.println("该数据是从" + address + "这台电脑中的" + port + "端口发送的");

        //4.释放资源
        ds.close();
    }
}
