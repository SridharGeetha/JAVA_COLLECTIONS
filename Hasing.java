import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.TreeSet;

public class Hasing {
     public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(30);
        set.add(120);
        set.add(160);
        set.add(108);
        // System.out.println(set);
        LinkedHashSet<Integer> lSet = new LinkedHashSet<>();
        lSet.add(10);
        lSet.add(30);
        lSet.add(120);
        lSet.add(160);
        lSet.add(108);
        // System.out.println(lSet);
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(30);
        list.add(120);
        list.add(160);
        list.add(108);
        // Integer a = list.get(2);
        // System.out.println(a);

        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        
        Iterator<Integer> it = list.descendingIterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
     }
}
