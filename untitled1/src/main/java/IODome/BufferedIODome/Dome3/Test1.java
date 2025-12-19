package IODome.BufferedIODome.Dome3;

import java.io.*;
import java.util.*;

public class Test1 {
    public static void main(String[] args) throws IOException {
        /**需求：
         * 把《出师表》的文章顺序进行恢复到下一个新文件中
         */
        /**
         * 2.b
         * 3.c
         * 5.f
         * 1.a
         * 4.d
         * 根据序号进行排序
         */

//        ArrayList<String> arr = new ArrayList<>();
//        arr.add("2.b");
//        arr.add("3.c");
//        arr.add("5.f");
//        arr.add("1.a");
//        arr.add("4.a");
//
//        Collections.sort(arr);
//        System.out.println(arr);
        //创建字符缓存流
        BufferedReader br = new BufferedReader(new FileReader("E:\\FileTest\\aaa\\csb.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("E:\\FileTest\\bbb\\csb.txt"));

        //创建一个集合
//        TreeSet<String> set = new TreeSet<String>(new Comparator<String>() {
//            @Override
//            public int compare(String o1, String o2) {
//                return o1.charAt(0) - o2.charAt(0);
//            }
//        });
        TreeMap<Integer, String> map = new TreeMap<>();

        String string;
        while ((string = br.readLine()) != null) {
            String[] str = string.split("\\.");
            map.put(Integer.parseInt(str[0]), string);
        }
        br.close();
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            bw.write(entry.getValue());
            bw.newLine();
        }
//        Collections.sort(arr, new Comparator<String>() {
//            @Override
//            public int compare(String o1, String o2) {
//                int i1 = Integer.parseInt(o1.split("\\.")[0]);
//                int i2 = Integer.parseInt(o2.split("\\.")[0]);
//                //i1未排序 i2已经排序
//                //i1-i2>0表示i1比已经排好序的大 放后面
//                //i1-i2<0表示i1比已经排好序的小 放前面
//                return i1 - i2;
//            }
//        });
//        for (int i = 0; i < arr.size(); i++) {
//            bw.write(arr.get(i));
//            bw.newLine();
//        }

        bw.close();

    }
}