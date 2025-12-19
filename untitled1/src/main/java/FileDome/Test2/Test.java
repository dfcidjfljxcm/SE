package FileDome.Test2;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class Test {
    public static void main(String[] args) throws IOException {
//        File file = new File("E:\\FileTest\\a.txt");
//
//        //判断是否为文件夹 isDirectory
//        System.out.println(file.isDirectory());
//
//        //判断是否为文件 isFile
//        System.out.println(file.isFile());
//
//        File file1 = new File("E:\\FileTest\\c.txt");
//
//        //判断此路径名表示的File是否存在
//        System.out.println(file.exists());
//        System.out.println(file1.exists());
//        System.out.println("=====================");
//        //返回文件的大小（字节数量）
//        System.out.println(file.length());
//
//        System.out.println("=====================");
//        long l = file.lastModified();
//        System.out.println(l);
//
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//        System.out.println("===============");
//        System.out.println(sdf.format(new Date(l)));
//
//
//        System.out.println("==================");
//        File file2 = new File("E:\\FileTest\\c.txt");
//        System.out.println(file2.createNewFile());


//        File file=new File("E:\\FileTest\\mkdirs");
//        System.out.println(file.mkdir());
//
//        file=new File(file+"//s");
//        System.out.println(file.mkdir());

        //删除文件或文件夹
        //注:只能删除空文件夹
        //删除文件
//        File file = new File("E:\\FileTest\\a.txt");
//        System.out.println(file.delete());

//        //删除文件夹
//        File file = new File("E:\\FileTest\\mkdir");
//        System.out.println(file.delete());

//        //获取当前路径下所有的内容
//        File file = new File("E:\\FileTest");
//        String[] list = file.list();
////        [aaa, b.txt, c.txt, mkdirs]
//        System.out.println(Arrays.toString(list));


        //列出可用的文件系统根
//        File[] files = File.listRoots();
//        System.out.println(Arrays.toString(files));//[C:\, D:\, E:\, G:\]

        //利用文件名过滤器获取当前该路径下所有内容
//        File file = new File("e:\\FileTest");
//        FilenameFilter filter = new FilenameFilter() {
//            @Override
//            public boolean accept(File dir, String name) {
//                return name.equals("b.txt");
//            }
//        };
//        String[] list = file.list(filter);
//        System.out.println(Arrays.toString(list));

        //获取当前该路径下所有内容
        //list获取的是文件名称
        //listFiles获取的是文件的路径
//        File file = new File("E:\\FileTest");
//        [E:\FileTest\aaa, E:\FileTest\b.txt, E:\FileTest\c.txt, E:\FileTest\mkdirs]
//        System.out.println(Arrays.toString(file.listFiles()));


        File file = new File("E:\\FileTest\\aaa");
        File[] files = file.listFiles();
        System.out.println(Arrays.toString(files));
    }
}