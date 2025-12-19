package IODome.DomeTest;

import java.io.File;

public class Test4 {
    public static void main(String[] args) {
        File file = new File("E:\\FileTest\\aaa\\ccc");
        File[] files = file.listFiles();
        for (File f : files) {
            if (f.isDirectory()) {
                String str = "hhh";
                File file1 = new File(f + str);
                file1.mkdir();
            }
        }
    }
}
