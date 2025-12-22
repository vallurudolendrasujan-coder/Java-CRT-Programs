import java.util.*;

public class ExampleForLinkedHashSet {
    public static void main(String[] args) {

        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        lhs.add(10);
        lhs.add(20);
        lhs.add(30);
        lhs.add(40);

        System.out.println(lhs);

        for (Integer i : lhs) {
            System.out.println(i);
        }
    }
}
