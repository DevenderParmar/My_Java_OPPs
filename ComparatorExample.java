import java.lang.*;
import java.util.*;

class Student implements Comparable<Student> {
    String name;

    Student(String name) {
        this.name = name;
    }

    public int compareTo(Student s) {
        return this.name.compareTo(s.name); // fixed method name
    }
}

public class ComparatorExample {
    public static void main(String[] args) {

        List<Student> l = new ArrayList<>(); // added 'new'

        l.add(new Student("Om"));
        l.add(new Student("Jai"));
        l.add(new Student("Jagadish"));

        Collections.sort(l); // sorting the list

        for (Student s : l) {
            System.out.println(s.name);
        }
    }
}