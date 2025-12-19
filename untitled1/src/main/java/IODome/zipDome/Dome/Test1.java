package IODome.zipDome.Dome;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //创建一个File解压文件夹
        File file1 = new File("E:\\FileTest\\bbb.zip");
        //解压后文件夹的目的地
        File file2 = new File("E:\\FileTest\\ccc");

        unzip(file1, file2);


    }
    //定义一个方法用来解压
    public static void unzip(File src,File dest) throws IOException {
        //解压的本质：把压缩包里面的每一个文件或者文件夹读取出来，按照层级拷贝到目的地当中
        //创建一个解压缩流用来读取压缩包中的数据
        ZipInputStream zip = new ZipInputStream(new FileInputStream(src));
        //要先获取到压缩包里面的每一个zipentry对象
        //表示当前在压缩包中获取到的文件或者文件夹
        ZipEntry entry;
        while((entry = zip.getNextEntry()) != null){
            System.out.println(entry);
            if(entry.isDirectory()){
                //文件夹：需要在目的地dest处创建一个同样的文件夹
                File file = new File(dest,entry.toString());
                file.mkdirs();
            }else{
                //文件：需要读取到压缩包中的文件，并把他存放到目的地dest文件夹中（按照层级目录进行存放）
                FileOutputStream fos = new FileOutputStream(new File(dest,entry.toString()));
                int b;
                while((b = zip.read()) != -1){
                    //写到目的地
                    fos.write(b);
                }
                fos.close();
                //表示在压缩包中的一个文件处理完毕了。
                zip.closeEntry();
            }
        }
        zip.close();
    }

//    public static void unzip(File src, File dest) throws IOException {
////        //解压的本质：把压缩包里面的每一个文件夹或者文件读取出来，按照层级拷贝到目的地当中
////
////        //创建一个解压缩流出来读取压缩包中的数据
//        ZipInputStream zip = new ZipInputStream(new FileInputStream(src));
////
////        //要先获取压缩包里面的每一个zipEntry对象
////        //表示当前在压缩包中获取的文件或者文件夹
//        ZipEntry entry;
//        while ((entry = zip.getNextEntry()) != null) {
//            System.out.println(entry);
//            if (entry.isDirectory()) {
//                //文件夹
//                File file = new File(dest, entry.toString());
//                file.mkdirs();
//            } else {
//                //文件
//                //把文件里面的东西输出到文件里面
//                FileOutputStream fos = new FileOutputStream(new File(dest, entry.toString()));
//                int len;
//                while ((len = zip.read()) != -1) {
//                    fos.write(len);
//                }
//                fos.close();
//                zip.closeEntry();
//            }
//        }
//        zip.close();
//    }
}
