package FileDome.Test3;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;

public class Test1 {
    public static void main(String[] args) throws Exception {
        /**
         * 在当前模块下的aaa文件夹中创建一个a.txt
         */
//        File file = new File("E:\\FileTest\\aaa\\a.txt");
//        System.out.println(file.createNewFile());
        /**
         * 定义一个方法找某一个文件夹中，是否有以avi结尾的电影
         * （暂时不需要考虑子文件夹）
         */

        File file = new File("E:\\FileTest");
        System.out.println(getFileAvi(file));

        /**
         * 找到文件夹中所有以avi结尾的电影（需要考虑子文件夹）
         */

//        File[] files = file.listFiles(new FilenameFilter() {
//
//            //判断是不是文件夹 是文件夹继续 递归？
//            @Override
//            public boolean accept(File dir, String name) {
//                System.out.println(dir + "\\" + name);
//                return true;
//            }
//        });
//
//
//        System.out.println(Arrays.toString(files));

        /**
         * 删除一个多级文件夹
         */

        /**统计一个文件夹中每种文件的个数并打印。（考虑子文件夹）
         */
    }

    public static boolean getFileAvi(File file) {
        File[] files = file.listFiles();
        //避免出现空文件夹
        if (files == null || files.length == 0) {
            return false;
        }
        for (File f : files) {
            if (f.isFile() && f.getName().endsWith(".txt")) {
                return true;
            }
        }
        return false;
    }
}
