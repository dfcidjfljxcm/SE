package FileDome.Test3;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test4 {
    public static void main(String[] args) {
        /**
         * 统计一个文件夹中每种文件的个数并打印。（考虑子文件夹）
         */
        Map<String, Integer> map = new HashMap<>();
        File file = new File("E:\\slwl ");
        Map<String, Integer> countType = getCountType(file, map);

        Set<Map.Entry<String, Integer>> entries = countType.entrySet();
        for (Map.Entry<String, Integer> entry : entries) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }

    public static Map<String, Integer> getCountType(File file, Map<String, Integer> map) {
        //遍历文件夹
        File[] files = file.listFiles();
        if (files != null) {
            for (File f : files) {
                //判断是不是文件
                if (f.isFile()) {
                    //文件类型是否出现过，没有出现过添加到集合中去
                    String name = f.getName();
                    System.out.println(name);

                    String[] str = name.split("\\.");
                    String str1 = str[str.length - 1];
                    if (map.containsKey(str1)) {
                        int count = map.get(str1) + 1;
                        map.put(str1, count);
                    } else {
                        map.put(str1, 1);
                    }
                } else {
                    //递归调用
                    getCountType(f, map);
                }
            }
        }
        return map;
    }
}