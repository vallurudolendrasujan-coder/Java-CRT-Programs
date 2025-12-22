import java.util.*;

public class ExampleForLinkedHashMap {
    public static void main(String[] args) {

        LinkedHashMap<String, Object> lhm = new LinkedHashMap<>();
        lhm.put("Name", "ABC");
        lhm.put("Age", 21);

        System.out.println(lhm);

        for (Object key : lhm.keySet()) {
            System.out.println(key);
        }

        for (Object entry : lhm.entrySet()) {
            System.out.println(entry);
        }
    }
}
