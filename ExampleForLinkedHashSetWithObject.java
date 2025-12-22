import java.util.*;

class Student {
    private String rollNo;
    private String name;
    private String email;

    Student(String rollNo, String name, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return "Student[rollNo=" + rollNo + ", name=" + name + ", email=" + email + "]";
    }
}

public class ExampleForLinkedHashSetWithObject {
    public static void main(String[] args) {

        LinkedHashSet<Student> lhs = new LinkedHashSet<>();
        lhs.add(new Student("A111", "Tulasi", "tulasi@gmail.com"));
        lhs.add(new Student("A112", "Sreenadh", "sreenadh@gmail.com"));

        for (Student s : lhs) {
            System.out.println(s);
        }
    }
}
