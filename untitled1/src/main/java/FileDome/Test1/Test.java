package FileDome.Test1;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Test {
    public static void main(String[] args) throws IOException {
        //File
        //在桌面创建一个txt文件
        //C:\Users\lenovo\Desktop
        String str = "E:\\FileTest\\a.txt";
//        File file = new File(str);
//        System.out.println(file);

        File file = new File(str);

        boolean newFile = file.createNewFile();
        System.out.println(newFile);




    }
}
