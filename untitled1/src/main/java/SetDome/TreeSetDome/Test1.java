package SetDome.TreeSetDome;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

public class Test1 {
    public static void main(String[] args) {
        TreeSet<Integer> integerTreeSet = new TreeSet<>();
        Collections.addAll(integerTreeSet, 1, 8, 9, 44, 57, 1, 6, 9);

//        System.out.println(integerTreeSet);

        Iterator<Integer> iterator = integerTreeSet.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == 57) {
                iterator.remove();
            }
        }
        for (Integer i : integerTreeSet) {
            System.out.print(i + " ");
        }
    }
}
