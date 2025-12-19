package IODome.BufferedIODome.Dome2;

import java.io.*;

public class Test1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("E:\\FileTest\\aaa\\a.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("E:\\FileTest\\bbb\\a.txt", true));

        String string;
        int i = 0;
        //细节：readLine方法在读取的时候，一次读一整行，遇到回车结束
        //     但是它不会把回车换行读到内存中 需要手动换行
//        while ((string = br.readLine()) != null) {
////            bw.write(string);
//            bw.write(string);
//            bw.newLine();
//        }

        while ((string = br.readLine()) != null) {
            System.out.println(string);
        }
        bw.close();
        br.close();


    }
}
