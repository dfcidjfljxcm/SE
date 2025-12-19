package IODome.practiceDome.Dome;

import cn.hutool.core.io.file.FileReader;

import java.util.ArrayList;
import java.util.List;

public class Test4 {
    public static void main(String[] args) {
        /**
         * 随机点名器4
         * 文件里面存储了班级同学的信息，每一个信息占一行
         * 格式：张三-男-23
         * 通过运行程序实现随机点名器
         * 运行效果：
         *      被点到名的学生不会再被点到
         *      如果班级中所有的学生都点完了，需要自动的重新开启第二轮点名
         *      细节1：假设班级有10个学生，每一轮中每一位学生只能被点到一次，程序运行10次，第一轮结束
         *      细节2：第11次运行的时候，我们自己不需要手动操作本地文件，要求查询自动开始第二轮点名
         *
         */

        FileReader fr = new FileReader("E:\\FileTest\\name.txt");
        List<String> list = fr.readLines();
        ArrayList<String> arrName = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            arrName.add(list.get(i));
        }
        //点到名的学生移出集合
        //判断集合是否为null 为null开始下一轮点名
        for (int i = 0; i < 2; i++) {
            System.out.println("第"+(i+1)+"点名");

            for (int j = 0; j< arrName.size(); j++) {
                String name = arrName.remove(j);
                System.out.println(name);
                if(arrName.isEmpty()){
                    //开始下一轮点名

                }
            }
        }
    }
}
