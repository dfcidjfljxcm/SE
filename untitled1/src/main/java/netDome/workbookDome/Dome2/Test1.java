package netDome.workbookDome.Dome2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //客户端：发送一条数据，接收服务端反馈的消息并打印

//        Socket socket = new Socket("localhost", 10086);
//
//
//        OutputStream outputStream = socket.getOutputStream();
//        Scanner sc = new Scanner(System.in);
//        PrintWriter pw = new PrintWriter(new OutputStreamWriter
//                (outputStream, StandardCharsets.UTF_8), true);
//        while (true) {
//            System.out.println("输入要传输的数据");
//            String str = sc.next();
//            pw.println(str);
//            socket.shutdownOutput();
//            if (str.equals("exit")) {
//                break;
//            }
//
//            InputStream inputStream = socket.getInputStream();
//            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
//            String nStr;
//            while ((nStr = br.readLine()) != null) {
//                System.out.println(nStr);
//            }
//        }
//        socket.close();

        Socket socket = new Socket("127.0.0.1",10000);

//        OutputStream os = socket.getOutputStream();
//        os.write("hello".getBytes());
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(),StandardCharsets.UTF_8));
        bw.write("hello");
        // os.close();如果在这里关流,会导致整个socket都无法使用
        socket.shutdownOutput();//仅仅关闭输出流.并写一个结束标记,对socket没有任何影响

        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//        String line;
//        while((line = br.readLine())!=null){
//            System.out.println(line);
//        }
        br.close();
//        os.close();
        socket.close();
    }
}
