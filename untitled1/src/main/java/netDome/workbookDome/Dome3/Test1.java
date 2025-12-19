package netDome.workbookDome.Dome3;

import java.io.*;
import java.net.Socket;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //客户端：将本地文件上传到服务器，接收服务器的反馈
        //服务器：接收客户端生成的文件，上传完毕之后给出反馈
        Socket socket = new Socket("127.0.0.1", 10086);

        //从本地上传文件
//        OutputStream outputStream = new FileOutputStream("E:\\FileTest\\aaa\\socket.mp4");
        FileInputStream fis = new FileInputStream("E:\\FileTest\\aaa\\socket.mp4");
        BufferedInputStream bis = new BufferedInputStream(fis);

        OutputStream outputStream = socket.getOutputStream();
        BufferedOutputStream bos = new BufferedOutputStream(outputStream);


        byte[] bytes = new byte[1024];
        int len;

        while ((len = bis.read(bytes)) != -1) {
            bos.write(bytes, 0, len);
        }

        //往服务器写入结束标记
        socket.shutdownOutput();

        //3.接收服务器的回写数据
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        String line = br.readLine();
        System.out.println(line);

        socket.close();
    }
}