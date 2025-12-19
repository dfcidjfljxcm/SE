package streamTest;

import duotai.Person;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test4 {
    public static void main(String[] args) {
        /**
         * - 案例需求
         *   现在有两个ArrayList集合，
         *   第一个集合中存储6名男演员的名字和年龄
         *   "张三,23"
         *   "李四,28"
         *   "王五,24"
         *   "赵六,26"
         *   ","
         *   "张三,23"
         *   第二个集合中存储6名女演员的名字和年龄
         *   姓名和年龄中间用逗号隔开。比如：张三,23
         *   要求完成如下的操作
         *   - 男演员只要名字为3个字的前三人
         *   - 女演员只要姓林的，并且不要第一个
         *   - 把过滤后的男演员姓名和女演员姓名合并到一起
         *   将上一步的演员信息封装成Actor对象
         *   就所有的演员对象都保存到List集合中
         */
        ArrayList<String> bodyList = new ArrayList<>();
        ArrayList<String> girlList = new ArrayList<>();

        Collections.addAll(bodyList, "张无忌,15", "张强,20", "张三丰,100", "张翠山,40", "张良,35", "王麻子,37");
        Collections.addAll(girlList, "周芷若,14", "赵敏,13", "林青霞,28", "林黛玉,18", "王五,24", "林赵六,26");

        //男演员只要名字为3个字的前三人
        //先把名字拿出来，然后再比较名字的长度
        Stream<String> bodyStream = bodyList.stream().filter(s -> s.split(",")[0].length() == 3).limit(3);

        //女演员只要姓林的，并且不要第一个
//        Stream<String> girlStream = girlList.stream().filter(s -> s.charAt(0) == '林').skip(1);
        Stream<String> girlStream = girlList.stream().filter(s -> s.split(",")[0].startsWith("林")).skip(1);

        //把过滤后的男演员姓名和女演员姓名合并到一起
        Stream<String> actorStream = Stream.concat(bodyStream, girlStream);
//        actorStream.forEach(System.out::println);

//        //将上一步的演员信息封装成Actor对象
//        List<Actor> actors = actorStream.map(s -> s.split(","))          // 切成数组
//                .filter(arr -> arr.length == 2)  // 防止格式错乱
//                .map(arr -> new Actor(
//                        arr[0],                  // name
//                        Integer.parseInt(arr[1]) // age
//                ))
//                .collect(Collectors.toList());
//        Iterator<Actor> iterator = actors.iterator();
//        while (iterator.hasNext()) {
//            Actor actor = iterator.next();
//            System.out.println(actor);
//        }

//        List<Actor> actors = actorStream.map(s -> (new Actor(s.split(",")[0], Integer.parseInt(s.split(",")[1])))).
//                collect(Collectors.toList());
//        for (Actor actor : actors) {
//            System.out.println(actor);
//        }
        List<Actor> collect = actorStream.map(new Function<String, Actor>() {
            @Override
            public Actor apply(String s) {
                String name = s.split(",")[0];
                int age = Integer.parseInt(s.split(",")[1]);
                return new Actor(name, age);
            }
        }).collect(Collectors.toList());

        System.out.println(collect);

    }
}

