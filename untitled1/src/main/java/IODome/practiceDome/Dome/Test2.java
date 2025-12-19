package IODome.practiceDome.Dome;

import cn.hutool.core.io.file.FileReader;

import java.io.FileNotFoundException;
import java.util.*;

public class Test2 {
    public static void main(String[] args) throws FileNotFoundException {
        /**
         * 随机点名器2
         * 文件里面存储了班级同学的信息，每一个信息占一行
         * 格式：张三-男-23
         * 通过运行程序实现随机点名器
         * 运行效果：
         *        70%的概率随机到男生
         *        30%的概率随机到女生
         *        总共随机100万次，统计结果
         *        观察：看男女比例是不是接近7：3
         */
        //用hutool工具包读取
        FileReader fr = new FileReader("E:\\FileTest\\name.txt");

        List<String> list = fr.readLines();
        ArrayList<String> boyList = new ArrayList<>(list);
        ArrayList<String> girlList = new ArrayList<>(list);
        //遍历集合 将男女分开放入两个集合中
        for (String str : list) {
            //张三-男-23
            String gender = str.split("-")[1];
            if ("男".equals(gender)) {
                //把男同学放一个集合里面
                boyList.add(str);
            } else {
                //把女同学放一个集合里面
                girlList.add(str);
            }
        }

        //随机一个数0~9
        //         0~6 7个数表示男
        //         7~9 3个数表示女
        //抽到男生的次数
        int boyCount = 0;
        //抽到女生的次数
        int girlCount = 0;
        Random random = new Random();


        //总共随机100万次
        for (int j = 0; j < 1000000; j++) {
            int i = random.nextInt(9);
            if (i >= 0 && i < 7) {
                //抽男生
                boyCount++;
            } else {
                //抽女生
                girlCount++;
            }
        }

        System.out.println(boyCount);
        System.out.println(girlCount);
    }
}
