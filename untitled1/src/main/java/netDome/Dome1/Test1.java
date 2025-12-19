package netDome.Dome1;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class Test1 {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress address = InetAddress.getByName("DESKTOP-C5JSI8I");
        System.out.println(address);

        System.out.println(address.getHostName());

        System.out.println(address.getHostAddress());


    }
}
