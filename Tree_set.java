import java.util.TreeSet;

public class Tree_set {
public static void main(String[] args) {
    TreeSet<Integer> ts = new TreeSet<>();
    ts.add(20);
    ts.add(10);
    ts.add(60);
    ts.add(40);
    ts.add(70);
    System.out.println(ts);

    System.out.println(ts.ceiling(40));// if 40 available it fetch it else it goes for higher element.
    System.out.println(ts.higher(40));// it always looking greater than 40.

    System.out.println(ts.floor(20));// like ceiling ang higher.
    System.out.println(ts.lower(20));
    System.out.println(ts.getFirst());
    // ts.clear();
    System.out.println(ts);
    System.out.println(ts.getFirst());// it give exception.
    System.out.println(ts.pollFirst());// but it give null.
}    
}