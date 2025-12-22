 import java.util.*;

public class ExampleForLinkedList {
    public static void main(String[] args) {
        LinkedList<Object> ll = new LinkedList<>();
        ll.add("Java");
        ll.add(10);
        ll.add(35.5);

        for (Object o : ll) {
            System.out.println(o);
        }
    }
}
