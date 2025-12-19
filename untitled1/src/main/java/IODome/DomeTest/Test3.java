package IODome.DomeTest;

import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test3 {
    public static void main(String[] args) throws IOException {
        /**
         * 文本文件中有以下的数据：
         * 2-1-9-4-7-8
         * 将文件中的数据进行排序，变成以下的数据
         * 1-2-4-7-8-9
         */
//        //创建一个字符输入流
//        FileReader fr = new FileReader("E:\\FileTest\\aaa\\c.txt");
//
//        //批量读取
//        char[] chars = new char[1024];
//        int read = fr.read(chars);
//        String str = new String(chars, 0, read);
//        System.out.println(str);

        String str = "2-1-9-4-7-8";
        //创建一个TreeSet的单列集合
        ArrayList<Integer> list = new ArrayList<>();
//        //根据"-"分割字符串
//        String[] split = str.split("-");
//        List<Integer> collect = new ArrayList<>(Stream.of(split).map(new Function<String, Integer>() {
//            @Override
//            public Integer apply(String s) {
//                return Integer.parseInt(s);
//            }
//        }).collect(Collectors.toList()));
//        Collections.sort(collect);
//        System.out.println(list);

        Integer[] array = Stream.of(str.split("-")).map(Integer::parseInt).sorted().toArray(Integer[]::new);
        System.out.println(Arrays.toString(array));
        //转换成字符串
        String r = Arrays.toString(array).replace(", ", "-");
        String substring = r.substring(1, r.length() - 1);
        System.out.println(substring);
    }
}
