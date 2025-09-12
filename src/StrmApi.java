import java.util.Arrays;
import java.util.List;

public class StrmApi {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2, 3, 8, 2, 1);
      int result=  list.stream()
                .filter(n->n%2==0)
                .map(n->n*2)
                .reduce(0,(c,e)->c+e);
        System.out.println(result);
    }
}
