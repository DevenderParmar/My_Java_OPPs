import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.*;

public class VectorExample {
    public static void main(String[] args) {

        // ArrayList<String> a = new ArrayList<>();
        Vector<String> a = new Vector<>();

        a.add("pizza");
        a.add("pizza");
        a.add("burger");
        a.add("fries");
        a.add("noodles");
        a.add("candy");
        a.add("cold drink");
        a.add("cake");
        a.add("Tea");
        a.add("coffee");
        a.add("pasta");
        a.add("Momo");
        a.add("ice cream");
        a.add("Sushi");

        System.out.println("original list = " + a);

        List<String> sub = a.subList(1, 3);
        System.out.println("sublist = " + sub);

        // Collections.sort(a);
        System.out.println("sorted list = " + a);

        System.out.println(a.get(2));
        System.out.println(a.remove(1));
        System.out.println("updated list = " + a);

        System.out.println(a.lastIndexOf("pizza"));

        System.out.println(a.set(1,"rohit"));
        System.out.println("updated list = "+a);

        System.out.println(a.contains("rohit"));
        System.out.println(a.contains("devn"));

        System.out.println();

    }
}