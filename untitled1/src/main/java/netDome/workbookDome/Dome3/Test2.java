package netDome.workbookDome.Dome3;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.UUID;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //服务器：接收客户端生成的文件，上传完毕之后给出反馈

        //传过来后数据的存放地址
        UUID uuid = UUID.randomUUID();
        String str = uuid.toString().replace("-", "");
        FileOutputStream fos = new FileOutputStream("E:\\FileTest\\bbb\\" + str + ".mp4");
        BufferedOutputStream bos = new BufferedOutputStream(fos);

        //接收客户端传输的数据
        ServerSocket ss = new ServerSocket(10086);
        Socket socket = ss.accept();
        socket.getInputStream();
        BufferedInputStream bis = new BufferedInputStream(socket.getInputStream());

        byte[] bytes = new byte[1024];
        int len;

        while ((len = bis.read(bytes)) != -1) {
            bos.write(bytes, 0, len);
        }
        System.out.println("接收完毕");

        //回写数据
        OutputStream outputStream = socket.getOutputStream();
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(outputStream));

        bw.write("上传成功，接收完毕");
        bw.newLine();
        bw.flush();

        socket.close();
        ss.close();
        System.out.println("fff");
    }
}