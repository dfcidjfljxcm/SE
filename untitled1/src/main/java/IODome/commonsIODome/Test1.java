package IODome.commonsIODome;

import cn.hutool.core.io.AppendableWriter;
import cn.hutool.core.io.FileUtil;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws IOException {

        File src = new File("E:\\FileTest\\aaa\\a.txt");
        File desc = new File("E:\\FileTest\\a.txt");

        FileUtils.copyFile(src, desc);

        FileUtil.copy(src, desc, true);


    }
}
