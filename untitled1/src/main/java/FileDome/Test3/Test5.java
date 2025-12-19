package FileDome.Test3;

import java.io.File;

public class Test5 {
    public static void main(String[] args) {
        //统计一个文件夹的总大小
        File file = new File("E:\\FileTest");
        int count = count(file);
        System.out.println("count:" + count);
    }

    //
    public static int count(File file) {
        int count = 0;
        File[] files = file.listFiles();
        for (File file1 : files) {
            if (file1.isFile()) {
                int sun = (int) file1.length();
                System.out.println(file1.getName() + ":" + sun);
                count = count + sun;
                System.out.println(count);
            } else {
                count = count + count(file1);
            }
        }
        return count;
    }
}
