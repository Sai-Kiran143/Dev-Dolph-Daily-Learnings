import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class HashTreeSet {
    public static void main(String[] args) {
        Set<Integer> set=new TreeSet<>();//TreeSet used to Sort  the elements in the set
        set.add(50);
        set.add(5);
        set.add(20);
        set.add(10);
        for (int s:set) {
            System.out.println(s);//Hash set used for the Storing Unique elements but the elements not get sorted.So we Use TreeSet
       }
//        Iterator<Integer> iterator=set.iterator();//Using Iterator
//        while (iterator.hasNext())
//        System.out.println(iterator.next());
    }
}
