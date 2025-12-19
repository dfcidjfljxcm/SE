package netDome.Dome4;

import cn.hutool.core.io.FileUtil;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.Provider;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //服务器端
        ServerSocket ss = new ServerSocket(10086);

        Socket accept = ss.accept();
        InputStream inputStream = accept.getInputStream();

        //把字节输入流转成字符输入流
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        int b;
        while ((b = bufferedReader.read()) != -1) {
            System.out.print((char) b);
        }
        inputStream.close();
        ss.close();
    }
}
