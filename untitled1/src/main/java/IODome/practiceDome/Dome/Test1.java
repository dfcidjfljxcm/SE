package IODome.practiceDome.Dome;

import cn.hutool.core.io.file.FileReader;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Test1 {
    public static void main(String[] args) throws FileNotFoundException {
        /**
         * 随机点名器1
         * 文件里面存储了班级同学的信息，每一个信息占一行
         * 格式：张三-男-23
         * 通过运行程序实现随机点名器
         * 第一次运行程序：随机同学姓名1（只显示名字）
         * 第二次运行程序：随机同学姓名2（只显示名字）
         * 第三次运行程序：随机同学姓名3（只显示名字）
         */
        //读取文件
//        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("E:\\FileTest\\name.txt")));

        //用hutool工具包读取
        FileReader fr = new FileReader("E:\\FileTest\\name.txt");

        List<String> list = fr.readLines();

        for (int i = 0; i < 50; i++) {
            Collections.shuffle(list);
            String nameStr = list.get(0);

            String name = nameStr.split("-")[0];
            System.out.println("第"+(i+1)+"次运行程序：随机同学"+name);
        }
    }
}
