package SetDome.TreeSetDome;

import java.util.Comparator;
import java.util.TreeSet;

public class Test3 {
    public static void main(String[] args) {
        //根据字符串的长度进行排序，如果长度相同根据首字母进行排序

        TreeSet<String> treeSet = new TreeSet<>(new Comparator<String>() {

            @Override
            public int compare(String o1, String o2) {
                int flag = o1.length() - o2.length();
                if (flag == 0) {
                    //长度相同，按照首字母进行排序
                    return o1.compareTo(o2);
                }
                return flag;
            }
        });

        treeSet.add("Abf");
        treeSet.add("Abfd");
        treeSet.add("A");
        treeSet.add("Ab");
        treeSet.add("Abg");
        treeSet.add("Abn");
        treeSet.add("Abf");

        System.out.println(treeSet);
    }
}
