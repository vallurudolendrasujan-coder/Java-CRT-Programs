import java.util.Vector;

public class ExampleForVector {
    public static void main(String[] args) {
        Vector<Object> v = new Vector<>();
        v.add(10);
        v.add("Java");

        for (Object o : v) {
            System.out.println(o);
        }
    }
}
