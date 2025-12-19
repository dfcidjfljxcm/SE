package MapDome;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Test1 {
    public static void main(String[] args) {

        Map<String, String> map = new HashMap<>();
        map.put("key1", "value1");
        map.put("key2", "value2");
        map.put("keyh", "value3");
        map.put("ke", "value4");
        //Map集合的遍历方式

        //方式一
        //键找值
//        Set<String> strings = map.keySet();
//        Iterator<String> iterator = strings.iterator();
//        while (iterator.hasNext()) {
//            String key = iterator.next();
//            System.out.println(key + "=" + map.get(key));
//        }

        //遍历方式二 键值对
//        Set<Map.Entry<String, String>> entries = map.entrySet();

//        for (Map.Entry<String, String> entry : entries) {
//            System.out.println(entry.getKey() + "=" + entry.getValue());
//        }

//        Iterator<Map.Entry<String, String>> iterator = entries.iterator();
//        while (iterator.hasNext()) {
//            Map.Entry<String, String> entry = iterator.next();
//            System.out.println(entry.getKey() + "=" + entry.getValue());
//        }

//        entries.forEach(Entry -> System.out.println(Entry.getKey() + "=" + Entry.getValue()));

        //Lambda表达式遍历
        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + "=" + value);
            }
        });


//        map.forEach((s1, s2) -> System.out.println(s1 + "=" + s2));
    }
}