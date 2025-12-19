package netDome.workbookDome.Dome4;

import java.io.*;
import java.net.Socket;
import java.util.UUID;

public class MyThread implements Runnable {
    Socket socket;

    public MyThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            socket.getInputStream();
            BufferedInputStream bis = new BufferedInputStream(socket.getInputStream());

            //传过来后数据的存放地址
            UUID uuid = UUID.randomUUID();
            String str = uuid.toString().replace("-", "");
            FileOutputStream fos = new FileOutputStream("E:\\FileTest\\ddd\\" + str + ".mp4");
            BufferedOutputStream bos = new BufferedOutputStream(fos);

            byte[] bytes = new byte[1024];
            int len;

            while ((len = bis.read(bytes)) != -1) {
                bos.write(bytes, 0, len);
            }
            System.out.println("接收完毕");

            //回写数据
            OutputStream outputStream = null;

            outputStream = socket.getOutputStream();
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(outputStream));

            bw.write("上传成功，接收完毕");
            bw.newLine();
            bw.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
