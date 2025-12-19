package IODome.practiceDome.Dome;

import cn.hutool.core.io.file.FileReader;

import java.util.Collections;
import java.util.List;

public class Test3 {
    public static void main(String[] args) {
        /**
         * 随机点名器3
         * 文件里面存储了班级同学的信息，每一个信息占一行
         * 格式：张三-男-23
         * 通过运行程序实现随机点名器
         * 第三次指定学生
         * 运行效果：
         * 第一次运行程序：随机同学姓名1（只显示名字）
         * 第二次运行程序：随机同学姓名2（只显示名字）
         * 第三次运行程序：指定学生姓名（只显示名字）
         */
        //用hutool工具包读取
        FileReader fr = new FileReader("E:\\FileTest\\name.txt");

        List<String> list = fr.readLines();

        for (int i = 0; i < 50; i++) {
            if (i == 2) {
                System.out.println("第" + (i + 1) + "次运行程序：张三");
            } else {
                Collections.shuffle(list);
                String nameStr = list.get(0);

                String name = nameStr.split("-")[0];
                System.out.println("第" + (i + 1) + "次运行程序：随机同学" + name);
            }
        }
    }
}