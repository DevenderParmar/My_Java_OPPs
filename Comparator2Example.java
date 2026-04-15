import java.util.*;

class Student1 {
    String name;
    int id;
    int marks;

    Student1(String name, int id, int marks) {
        this.name = name;
        this.id = id;
        this.marks = marks;
    }
}

class nameComparator implements Comparator<Student1> {
    public int compare(Student1 s1, Student1 s2) {
        return s1.name.compareTo(s2.name);
    }
}

class idComparator implements Comparator<Student1> {
    public int compare(Student1 s1, Student1 s2) {
        return s1.id - s2.id;
    }
}

class marksComparator implements Comparator<Student1> {
    public int compare(Student1 s1, Student1 s2) {
        return s1.marks - s2.marks;
    }
}

public class Comparator2Example {
    public static void main(String[] args) {
        List<Student1> l = new ArrayList<>();

        l.add(new Student1("Shyani", 3, 100));
        l.add(new Student1("Ram", 1, 90));
        l.add(new Student1("Shyam", 10, 95));
        
        // Choose ONE comparator at a time
        System.out.println("\nSort by Id:-");
        Collections.sort(l, new idComparator());

        for (Student1 s : l) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
        System.out.println("\nSort by name :-");
        Collections.sort(l, new nameComparator());

        for (Student1 s : l) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
        System.out.println("\nSort by marks:-");
        Collections.sort(l, new marksComparator());

        for (Student1 s : l) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}