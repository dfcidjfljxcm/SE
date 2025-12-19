package CollectionTest;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

public class Test1 {

    public static void main(String[] args) {
        Collection<String> arr = new ArrayList();
        arr.add("a");
        arr.add("a");
        arr.add("b");
        arr.add("c");
        arr.add("d");

        //迭代器遍历
//        Iterator<String> iter = arr.iterator();
//        while (iter.hasNext()) {
//            String next = iter.next();
//            System.out.print(next + " ");
//        }


        //增强for循环
//        for (String str : arr) {
//            System.out.print(str+" ");
//        }

        //Lambda表达式遍历
        //arr.forEach(s->System.out.print(s+" "));
        /**
         * 底层原理：
         * 其实也会自己遍历集合，依次得到每一个元素
         * 把得到的每一个元素，传递给下面的accept方法
         * s依次表示集合中的每一个数据
         */
//        arr.forEach(new Consumer<String>() {
//            @Override
//            public void accept(String s) {
//                System.out.print(s+" ");
//            }
//        });
        arr.forEach(s -> System.out.print(s + " "));
    }
}