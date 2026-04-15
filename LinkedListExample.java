import java.util.*;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> a = new LinkedList<>();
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
        
        System.out.println(a.peek());
        System.out.println(a.poll());
        
        System.out.println("Updated list = " + a);
        
        System.out.println(a.peekFirst());
        System.out.println("Updated list = " + a);
        System.out.println(a.peekLast());
        System.out.println("Updated list = " + a);
        System.out.println(a.contains("pasta"));
        System.out.println("Updated list = " + a);
        System.out.println(a.remove());
        System.out.println("Updated list = " + a);
        a.offer("mayank");
        System.out.println("Updated list = " + a);

    }
}
