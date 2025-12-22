import java.util.*;

public class ExampleForCollection {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);

        for (Integer i : l) {
            System.out.println(i);
        }

        System.out.println("List: " + l);
    }
}
