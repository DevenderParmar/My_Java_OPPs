import java.util.*;

public class ExampleStack {
    public static void main(String[] args) {
        Stack<String> s = new Stack<>();
        s.push("apple");
        s.push("mango");
        s.push("kiwi");
        s.push("banana");

        System.out.println(s);
        
        System.out.println(s.pop());
        System.out.println(s);
    }
}
