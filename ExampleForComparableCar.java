import java.util.*;

class Car implements Comparable<Car> {
    int cost;
    Car(int c) { cost = c; }

    public int compareTo(Car c) {
        return this.cost - c.cost;
    }

    public String toString() {
        return "Car cost: " + cost;
    }
}

public class ExampleForComparableCar {
    public static void main(String[] args) {
        TreeSet<Car> ts = new TreeSet<>();
        ts.add(new Car(300));
        ts.add(new Car(100));
        ts.add(new Car(200));

        for (Car c : ts) {
            System.out.println(c);
        }
    }
}
