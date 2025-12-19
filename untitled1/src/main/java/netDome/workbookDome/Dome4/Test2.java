package netDome.workbookDome.Dome4;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.UUID;
import java.util.concurrent.*;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //创建线程池
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                3,
                10,
                60,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(2),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy());

        //服务器：接收客户端生成的文件，上传完毕之后给出反馈

        //接收客户端传输的数据
        ServerSocket ss = new ServerSocket(10086);
        while (true) {
            Socket socket = ss.accept();
//            new Thread(new MyThread(socket)).start();
            pool.submit(new MyThread(socket));
        }
    }
}