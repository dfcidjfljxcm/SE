package MapDome.treeMapTest;

import java.util.Comparator;
import java.util.TreeMap;

public class Test1 {
    public static void main(String[] args) {
        /**
         * 键：整数表示id
         * 值：字符串表示商品名称
         * 要求：按照id的升序排列，按照id的降序排列
         */
        TreeMap<Integer, String> tree = new TreeMap<>((o1, o2) -> o2 - o1);
        tree.put(3, "康师傅");
        tree.put(6, "娃哈哈");
        tree.put(4, "冰红茶");
        tree.put(2, "农夫山泉");
        tree.put(5, "茶π");
        System.out.println(tree);
    }
}
