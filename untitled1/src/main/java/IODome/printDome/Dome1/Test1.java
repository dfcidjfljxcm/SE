package IODome.printDome.Dome1;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;

public class Test1 {
    public static void main(String[] args) throws IOException {
//        PrintStream ps = new PrintStream("E:\\FileTest\\aaa\\a.txt");
//        ps.println(333);
//        ps.close();

        PrintWriter pw = new PrintWriter("E:\\FileTest\\aaa\\a.txt");
        pw.println("aaa");
        pw.println("bbb");
        pw.close();
    }
}
