package FileDome.Test3;

import java.io.File;

public class Test3 {
    public static void main(String[] args) {
        /**
         * 删除一个多级文件夹
         */
        //删除bbb文件夹
        File file = new File("E:\\FileTest\\ccc");
        deleteFile(file);
    }

    //采用递归处理
    //如果是文件或者空文件夹就删除
    //里面有文件就调用方法递归
    public static void deleteFile(File file) {
        File[] files = file.listFiles();
        if (files != null) {
            for (File file1 : files) {
                if (file1.isFile()) {
                    System.out.println(file1.delete());
                } else {
                    deleteFile(file1);
                }
            }
        }
        //删除自己
        file.delete();
    }
}
