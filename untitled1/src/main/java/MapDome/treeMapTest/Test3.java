package MapDome.treeMapTest;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.BiConsumer;

public class Test3 {
    public static void main(String[] args) {
        /**需求:字符串"aababcabcdabcde"
         * 请统计字符串中每一个字符出现的次数，并按照以下格式输出
         * 输出结果：
         * a(5)b(4)c(3)d(2)e(1)
         */

        TreeMap<String, Integer> map = new TreeMap<>();
        //定义一个字符串
        String str = "aababcabcdabcde99";
        //遍历字符串,将遍历出来字符当做主键添加到map集合中
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String chStr = ch + "";
            if (map.containsKey(chStr)) {
                int count = map.get(chStr);
                count = count + 1;
                map.put(chStr, count);
            } else {
                map.put(chStr, 1);
            }
        }
//        System.out.println(map);
        //a(5)b(4)c(3)d(2)e(1)
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        for (Map.Entry<String, Integer> entire : entries) {
            System.out.print(entire.getKey() + "(" + entire.getValue() + ")");
        }
        System.out.println();
        map.forEach(( s, integer) -> System.out.print(s + "(" + integer + ")"));
    }
}