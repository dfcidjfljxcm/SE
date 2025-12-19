package SetDome;

import java.util.*;
import java.util.function.Consumer;

public class Test1 {
    public static void main(String[] args) {
        /**
         * 利用Set系列的集合，添加字符串，并使用多种方式遍历
         * 迭代器
         * 增强for
         * Lambda表达式
         */

//        HashSet<Integer> set = new HashSet<>();
//        Collections.addAll(set, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        HashSet<String> set = new HashSet<>();
        Collections.addAll(set, "张三", "李四", "王五", "张三");

        //通过迭代器遍历
//        Iterator<Integer> iterator = set.iterator();
//        while (iterator.hasNext()) {
//            Integer next = iterator.next();
//            System.out.print(next + " ");
//        }

        //增强for
//        set.forEach(System.out::println);
//
//        for (String i : set) {
//            System.out.print(i + " ");
//        }
        //Lambda表达式遍历
//        set.forEach(item -> System.out.print(item + "  "));
//        set.forEach(s -> System.out.print(s + " "));
//        set.forEach(new Consumer<String>() {
//            @Override
//            public void accept(String s) {
//                System.out.print(s + " ");
//            }
//        });
//        System.out.println(set);

//        TreeSet<Integer> treeSet = new TreeSet<>();
//        Collections.addAll(treeSet, 1, 8, 5, 7, 44, 12, 9,1);
//        System.out.println(treeSet);

        System.out.println("abc".hashCode());
        System.out.println("aCd".hashCode());


    }
}
