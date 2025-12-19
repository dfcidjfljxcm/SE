package IODome.zipDome.Dome;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //压缩文件
        File src = new File("E:\\FileTest\\aaa\\gbkfile.txt");
        //压缩后的文件放那里
        File dest = new File("E:\\FileTest\\ddd\\");

        tozip(src, dest);

    }

    public static void tozip(File src, File dest) throws IOException {
        //创建压缩流
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(new File(dest, "a.zip")));

        //创建ZipEntry对象，表示压缩包里面的每一个文件和文件夹
        ZipEntry e = new ZipEntry("a.txt");
        zos.putNextEntry(e);
        FileInputStream fis = new FileInputStream(src);
        int len;

        while ((len = fis.read()) != -1) {
            zos.write(len);
        }
        zos.closeEntry();
        zos.close();
        fis.close();
    }
}
