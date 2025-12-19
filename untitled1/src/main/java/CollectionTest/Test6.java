package CollectionTest;

import java.util.*;

public class Test6 {
    public static void main(String[] args) {
        /**
         * 定义一个Map集合，键-表示省份名称province 值-表示市city,但是市会有多个
         * 添加完毕后，遍历结果格式如下：
         * ..省=..市,..市,..市,..市,..市
         */
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        ArrayList<String> cityList1 = new ArrayList<>();
        Collections.addAll(cityList1, "A1", "A2", "A3", "A4", "A5", "A6");

        ArrayList<String> cityList2 = new ArrayList<>();
        Collections.addAll(cityList2, "B1", "B2", "B3", "B4", "B5", "B6");

        ArrayList<String> cityList3 = new ArrayList<>();
        Collections.addAll(cityList3, "C1", "C2", "C3", "C4", "C5", "C5");

        map.put("A", cityList1);
        map.put("B", cityList2);
        map.put("C", cityList3);

        //遍历map集合
        Set<Map.Entry<String, ArrayList<String>>> entries = map.entrySet();
        for (Map.Entry<String, ArrayList<String>> entry : entries) {
            System.out.print(entry.getKey() + " = ");
//            for (int i = 0; i < entry.getValue().size(); i++) {
//                System.out.print(entry.getValue().get(i) + "，");
//                if (i == entry.getValue().size() - 1) {
//                    System.out.println(entry.getValue().get(i));
//                }
//            }
            StringJoiner sj = new StringJoiner("，", "", "");
            for (String city : entry.getValue()) {
                sj.add(city);
            }
            System.out.println(sj);
        }
    }
}
