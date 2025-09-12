import javax.jws.soap.SOAPBinding;
import java.util.HashMap;
import java.util.Map;

public class MapHashMap {
    public static void main(String[] args) {
        Map<Integer,String> map=new HashMap<>();
        map.put(1,"Sai");
        map.put(2,"Kiran");
        map.put(3,"Sai Kiran");

        System.out.println(map.keySet());
        for (Integer key:map.keySet()){
            System.out.println(key+":"+map.get(key));
        }
    }
}
