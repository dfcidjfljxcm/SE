package netDome.workbookDome.Dome1;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Test3 {
    public static void main(String[] args) throws IOException {
//        InputStream inputStream =new FileInputStream("E:\\FileTest\\name.txt");
//        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
//        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
//        String str;
//        while ((str = bufferedReader.readLine()) != null) {
//            System.out.println(str);
//        }
//        bufferedReader.close();

        InputStreamReader isr = new InputStreamReader(new FileInputStream("E:\\FileTest\\name.txt"));
        BufferedReader br = new BufferedReader(isr);
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
    }
}
