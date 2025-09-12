import java.util.ArrayList;
import java.util.List;

public class ArrList {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(3);
        list.add(4);
        list.add(2);
        System.out.println(list.remove(1));
        for (int n: list) {
            System.out.println(n);
        }


    }
}
