package FileDome.Test3;

import java.io.File;

public class Test2 {
    public static void main(String[] args) {
        /**
         * 找到文件夹中所有以avi结尾的电影（需要考虑子文件夹）
         */
        File file = new File("E:\\FileTest");
        fileAvi(file);

    }

    public static void fileAvi(File file) {
        //拿到file文件夹中所有的文件或者文件夹
        File[] files = file.listFiles();

        //遍历 判断 files
        for (File file1 : files) {
            if (file1.isFile()) {
                //判断文件结尾是不是.avi
                if (file1.getName().endsWith(".avi")) {
                    System.out.println(file1);
                }
            } else {
                //不是文件就是文件夹
                //递归
                fileAvi(file1);
            }
        }
    }
}
