package IODome.DomeTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws IOException {
        /**
         * 拷贝一个文件夹，考虑子文件夹
         */

        //创建一个字节输入流 要拷贝的文件
        File file1 = new File("E:\\FileTest\\aaa");

        //创建一个字节输出流  拷贝到哪里去
        File file2 = new File("E:\\FileTest\\bbb");

        copyDir(file1, file2);
    }

    /**
     * 是文件直接拷贝
     * 遇到文件夹使用递归
     *
     * @param source
     * @param dest
     * @throws IOException
     */
    public static void copyDir(File source, File dest) throws IOException {
        //创建文件夹
        dest.mkdirs();
        File[] files = source.listFiles();
        //细节:得到的数组files遍历的时候文件在前面，文件夹在后面
        for (File file : files) {
            if (file.isFile()) {
                //是文件直接拷贝
                copyFile(file, new File(dest, file.getName()));
            } else {
                //遇到文件夹使用递归
                copyDir(file, new File(dest, file.getName()));
            }
        }
    }

    //拷贝文件copyFile
    public static void copyFile(File source, File dest) throws IOException {
        FileInputStream fis = new FileInputStream(source);//输入
        FileOutputStream fos = new FileOutputStream(dest, true);//输出

        byte[] buffer = new byte[1024];
        int length;
        while ((length = fis.read(buffer)) != -1) {
            fos.write(buffer, 0, length);
        }
        fos.close();
        fis.close();
    }
}
