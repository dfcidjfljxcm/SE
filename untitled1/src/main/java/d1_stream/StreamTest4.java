package d1_stream;

import java.util.*;
import java.util.function.IntFunction;
import java.util.stream.Collectors;

public class StreamTest4 {
    public static void main(String[] args) {
        // 目标：Stream流的常见终结方法。
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("摔跤吧，爸爸", 9.5, "阿米尔汗"));
        movies.add(new Movie("三傻宝莱坞", 8.5, "阿米尔汗2"));
        movies.add(new Movie("三傻宝莱坞", 8.5, "阿米尔汗2"));
        movies.add(new Movie("阿甘正传", 7.5, "汤姆汉克斯"));

        // 1、forEach
        movies.stream().forEach(System.out::println);
        // 2、count
        long count = movies.stream().skip(2).count();
        System.out.println(count);
        // 3、取最大值
        Movie movie = movies.stream().max((m1, m2) -> Double.compare(m1.getScore(), m2.getScore())).get();
        System.out.println(movie);

        Movie movie2 = movies.stream().min((m1, m2) -> Double.compare(m1.getScore(), m2.getScore())).get();
        System.out.println(movie2);

        // 4、收集Stream流：把流中的数据恢复到集合或者数组中去。
        List<String> list = new ArrayList<>();
        list.add("张无忌");
        list.add("周芷若");
        list.add("赵敏");
        list.add("张强");
        list.add("张三丰");
        list.add("张三丰");

        // 收集到List集合
        List<String> names = list.stream().filter(s -> s.startsWith("张")).collect(Collectors.toList());
        System.out.println(names);
        names.add("张麻子");
        System.out.println(names);

        // 收集到Set集合
        Set<String> names2 = list.stream().filter(s -> s.startsWith("张")).collect(Collectors.toSet());
        System.out.println(names2);
        names2.add("张麻子");
        System.out.println(names2);

        // 收集到数组
        Object[] names3 = list.stream().filter(s -> s.length() == 3).toArray();
        System.out.println(Arrays.toString(names3));

        // 拓展
//        String[] names4 = list.stream().filter(s -> s.length() == 3).toArray(String[]::new);
//        System.out.println(Arrays.toString(names4));

        // 收到到Map集合。
        List<Movie> movies1 = new ArrayList<>();
        movies1.add(new Movie("摔跤吧，爸爸", 9.5, "阿米尔汗"));
        movies1.add(new Movie("三傻宝莱坞", 8.5, "阿米尔汗2"));
        movies1.add(new Movie("三傻宝莱坞", 8.5, "阿米尔汗2"));
        movies1.add(new Movie("阿甘正传", 7.5, "汤姆汉克斯"));

        Map<String, Double> map = movies1.stream().distinct().collect(Collectors.toMap(m -> m.getName(), m -> m.getScore()));
        System.out.println(map);
    }
}
