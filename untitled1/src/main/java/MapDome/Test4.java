package MapDome;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Test4 {
    public static void main(String[] args) {

        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        map.put("y1", "value1");
        map.put("y2", "value2");
        map.put("ke", "value3");
        map.put("ke4", "value4");
        map.put("key", "value5");
        map.put("ke6", "value6");
        Set<Map.Entry<String, String>> entries = map.entrySet();
        for (Map.Entry<String, String> entry : entries) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
