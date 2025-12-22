import java.util.*;

class Student {
    String rollNo, name;
    Student(String r, String n) {
        rollNo = r;
        name = n;
    }
    public String toString() {
        return rollNo + " " + name;
    }
}

public class ExampleForLinkedHashSet2 {
    public static void main(String[] args) {
        LinkedHashSet<Student> lhs = new LinkedHashSet<>();
        lhs.add(new Student("A1", "Tulasi"));
        lhs.add(new Student("A2", "Sreenadh"));

        for (Student s : lhs) {
            System.out.println(s);
        }
    }
}
