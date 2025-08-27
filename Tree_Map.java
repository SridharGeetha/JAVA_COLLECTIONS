import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

class Flight implements Comparable<Flight>
{
    String departure;
    String name;
    int price;
    int seat;
    public Flight(){

    }
    public Flight(String departure,String name,int price,int seat){
        this.departure = departure;
        this.name = name;
        this.price = price;
        this.seat = seat;
    }
    @Override
    public int compareTo(Flight f2) {
        String s1 = this.departure;
        String s2 = f2.departure;
        return s1.compareTo(s2);
    }
    public String toString(){
        return (
            "[ departure = "+departure+" name = "+name+" price = "+price+" seat = "+seat+" ]\n"
        );
    }
}

class CompareName implements Comparator<Flight>{

    @Override
    public int compare(Flight o1, Flight o2) {
        String name1 = o1.name;
        String name2 = o2.name;
        return name1.compareTo(name2);
    }

}
class ComparePrice implements Comparator<Flight>{

    @Override
    public int compare(Flight o1, Flight o2) {
        Integer price1 = o1.price;
        Integer price2 = o2.price;
        return price1.compareTo(price2);
    }

}
class CompareSeat implements Comparator<Flight>{

    @Override
    public int compare(Flight o1, Flight o2) {
        Integer seat1 = o1.seat;
        Integer seat2 = o2.seat;
        return seat1.compareTo(seat2);
    }

}


public class Tree_Map {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Flight> arr = new ArrayList<>();
        Collections.addAll(arr,
            new Flight("1.00", "AirIndia", 5000, 78),
            new Flight("7.00", "Indigo", 3000, 78),
            new Flight("3.00", "America", 56000, 78),
            new Flight("8.00", "China", 8000, 78),
            new Flight("2.00", "Airlines", 57000, 78),
            new Flight("5.00", "Emirates", 9000, 78),
            new Flight("4.00", "Korean Air", 3000, 78),
            new Flight("7.00", "Ussia Air", 50900, 78),
            new Flight("2.00", "Malsiya Airlines", 7000, 78),
            new Flight("1.00", "Aaaa", 5800, 78)
        );
        System.out.println("Enter the choice to Sort");
        System.out.println("1.departure");
        System.out.println("2.Name");
        System.out.println("3.price");
        System.out.println("4.seat");
        int choice = sc.nextInt();
        if(choice == 1){
            Collections.sort(arr);
            System.out.println(arr);
        }else if(choice == 2){
            Collections.sort(arr,new CompareName());
            System.out.println(arr);
        }else if(choice == 3){
            Collections.sort(arr,new ComparePrice());
            System.out.println(arr);
        }else{
            Collections.sort(arr,new CompareSeat());
            System.out.println(arr);
        }

    }
}
        // map.put(2,"helo");
        // map.put(5,"helo");
        // map.put(6,"helo");
        // map.put(9,"helo");
        // map.put(11,"helo");
        // map.put(3,"helo");
        // System.out.println(map);
        // Map<Integer,String> sub = map.subMap(5,11);
        // System.out.println(sub);
        // System.out.println(map.firstKey());
        // System.out.println(map.firstEntry());
        // System.out.println(map.lastKey());
        // System.out.println(map.lastEntry());
        // System.out.println(map.ceilingKey(3));
        // System.out.println(map.higherKey(9));
        // Set<Integer> keys = map.descendingKeySet();
        // for (Integer integer : keys) {
        //     System.out.print(integer+" ");
        // }
        // Map<Integer,String> maps = map.descendingMap();
        // Set<Map.Entry<Integer,String>> keySet = maps.entrySet();
        // for (Map.Entry<Integer,String> map2 : keySet) {
        //     System.out.println(map2);
        // }