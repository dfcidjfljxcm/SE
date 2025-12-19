package streamTest;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test1 {
    public static void main(String[] args) {
        //给一个集合以stream的方式拿取数据

//        ArrayList<String> list = new ArrayList<>();
//        Collections.addAll(list, "张三丰", "张无忌", "张翠山", "王二麻子", "张良", "谢广坤");


        //1.拿出stream流
//        list.stream().filter(s -> !s.startsWith("张")).forEach(System.out::println);

        //张无忌 周芷若 赵敏 张强 张三丰 张翠山 张良 王二麻子 谢广坤

        //limit 取前几个元素
        //skip 跳过前几个元素
        //练习 取张强 张三丰 张翠山
        //思路一：先取前
        //      张无忌 周芷若 赵敏 张强 张三丰 张翠山
        //思路二：先取后
        //      张强 张三丰 张翠山 张良 王二麻子 谢广坤


//        ArrayList<String> list1 = new ArrayList<>();
//        Collections.addAll(list1, "张无忌", "周芷若", "赵敏", "张强", "张三丰", "张翠山", "张良", "王二麻子", "谢广坤", "张三丰", "赵敏");
////        list1.stream().limit(6).skip(3).forEach(System.out::print);
//        System.out.println();
//        System.out.println(list1);
//        list1.stream().skip(3).limit(3).forEach(System.out::print);

        //集合去重
//        list1.stream().distinct().forEach();

        //数组Stream流
//        String[] arr = {"A", "B", "C", "D", "E", "F"};
//        Arrays.stream(arr).forEach(System.out::println);

//        int count = (int) list1.stream().filter(s -> s.length() == 3).distinct().count();
//
//        System.out.println(count);

        //将stream流收集到数组
//        String[] array = list1.stream().toArray(value -> new String[value]);
//        System.out.println(Arrays.toString(array));

        ArrayList<String> list = new ArrayList<>();

        //需求：把所有男性收集起来
        Collections.addAll(list, "张无忌-男-15", "周芷若-女-14", "赵敏-女-13", "张强-男-20",
                "张三丰-男-100", "张翠山-男-40", "张良-男-35", "王二麻子-男-37", "谢广坤-男-41");

        //收集到list集合里面
        List<String> list1 = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toList());
        System.out.println(list1);

        //收集到set集合里面
        Set<String> collect = list.stream().filter(s -> "男".equals(s.split("-")[1])).collect(Collectors.toSet());
        System.out.println(collect);

        /**
         *   toMap : 参数一表示键的生成规则
         *           参数二表示值的生成规则
         * 参数一：
         *       Function泛型一：表示流中每一个数据的类型
         *               泛型二：表示Map集合中键的数据类型
         *        方法apply形参：依次表示流里面的每一个数据
         *               方法体：生成键的代码
         *               返回值：已经生成的键
         * 参数二：
         *        Function泛型一：表示流中每一个数据的类型
         *                泛型二：表示Map集合中值的数据类型
         *
         *       方法apply形参：依次表示流里面的每一个数据
         *               方法体：生成值的代码
         *               返回值：已经生成的值
         * */
        //收集到Map集合里面
        Map<String, Integer> map = list.stream()
                .filter(s -> "男".equals(s.split("-")[1]))
                .collect(Collectors.toMap(new Function<String, String>() {
                                              @Override
                                              public String apply(String s) {
                                                  //张无忌-男-15
                                                  return s.split("-")[0];
                                              }
                                          },
                        new Function<String, Integer>() {
                            @Override
                            public Integer apply(String s) {
                                return Integer.parseInt(s.split("-")[2]);
                            }
                        }));

        Map<String, Integer> map1 = list.stream().
                filter(s -> "男".equals(s.split("-")[1])).//筛选出男的流

                        collect(Collectors.toMap(
                        //添加键值
                        new Function<String, String>() {//把单列集合转换成双列集合
                            @Override
                            public String apply(String s) {
                                return s.split("-")[0];
                            }
                        },
                        //添加值值
                        new Function<String, Integer>() {
                            @Override
                            public Integer apply(String s) {
                                return Integer.parseInt(s.split("-")[2]);
                            }
                        }));
        Map<String, Integer> map2 = list.stream().filter(s -> "男".equals(s.split("-")[1])).
                collect(Collectors.toMap(
                        s -> s.split("-")[0],
                        s -> Integer.parseInt(s.split("-")[2])));


    }
}
