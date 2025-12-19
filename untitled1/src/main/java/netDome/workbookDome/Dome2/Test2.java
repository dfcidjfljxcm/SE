package netDome.workbookDome.Dome2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //服务端：接收数据并打印，再给客户端反馈消息
//        ServerSocket ss = new ServerSocket(10086);
//
//        Socket socket = ss.accept();
//        InputStream inputStream = socket.getInputStream();
//
//        BufferedReader bf = new BufferedReader(new InputStreamReader(inputStream));
//
//        Scanner sc = new Scanner(System.in);
//        String len;
//        while (true) {
//            while ((len = bf.readLine()) != null) {
//                System.out.println(len);
//            }
//            System.out.println("看看我执行了没");
//            if (len.equals("exit")) {
//                break;
//            }
//
//            OutputStream outputStream = socket.getOutputStream();
//            PrintWriter pw = new PrintWriter(outputStream);
////            String str = sc.next();
//            String str="哥们，你谁啊";
//            pw.println(str);
//        }
//        ss.close();
        ServerSocket ss = new ServerSocket(10000);

        Socket accept = ss.accept();

//        InputStream is = accept.getInputStream();
//        int b;
//        while((b = is.read())!=-1){
//            System.out.println((char) b);
//        }
        BufferedReader br = new BufferedReader(new InputStreamReader(accept.getInputStream()));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

//        System.out.println(br.readLine());
        System.out.println("看看我执行了吗?");

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(accept.getOutputStream()));
        bw.write("你谁啊?");
        bw.newLine();
        bw.flush();

        bw.close();
//        is.close();
        accept.close();
        ss.close();
    }
}