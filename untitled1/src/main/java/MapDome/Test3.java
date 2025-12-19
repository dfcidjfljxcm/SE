package MapDome;

import java.lang.reflect.Array;
import java.util.*;

public class Test3 {
    public static void main(String[] args) {
        /**
         * 某个班级80名学生，现在需要组成秋游活动，班长提供了4个经典依次是（A B C D）
         * 每个学生只能选择一个景点，请统计出最终那个景点想去的人数最多
         */

        //创建一个HashMap集合 键存储 A B C D  值：表示次数
        HashMap<String, Integer> map = new HashMap<>();

        //定义一个数组来存储景点
        String[] arr = {"A", "B", "C", "D"};
        //定义一个集合来存放同学们的投票
        ArrayList<String> list = new ArrayList<>();

        Random rand = new Random();
        for (int i = 0; i <= 80; i++) {
            int nextInt = rand.nextInt(0, 4);
            list.add(arr[nextInt]);
        }


        //将list集合中的数据统计并放入HashMap集合中
        for (String str : list) {
            if (map.containsKey(str)) {
                //在map集合中已经存在，给value加一
                int count = map.get(str);
                count = count + 1;
                map.put(str, count);
            } else {
                //不存在 给map集合中添加景点
                map.put(str, 1);
            }
        }

        //比较map集合中的值，找到最大的
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        int temp = 0;
        for (
                Map.Entry<String, Integer> entry : entries) {
            if (entry.getValue() > temp) {
                temp = entry.getValue();
            }
        }
        //找到最大值对应的景点
        for (
                Map.Entry<String, Integer> entry : entries) {
            if (entry.getValue() == temp) {
                System.out.println(entry.getKey() + ":" + entry.getValue());
            }
        }
        System.out.println(map );
    }
}

