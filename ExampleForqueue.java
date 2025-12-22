import java.util.*;

public class ExampleForQueue {
    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(10);
        pq.add(20);
        pq.add(30);

        System.out.println(pq);

        for (Integer i : pq) {
            System.out.println(i);
        }

        System.out.println("Removed: " + pq.poll());
    }
}
