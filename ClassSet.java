import java.util.HashSet;

public class ClassSet {
    public static void main(String[] args) {
        HashSet<Object> h = new HashSet<>(); // angular bracket is generic

        h.add('j');
        h.add(1239);
        h.add('j');
        h.add(1239);
        h.add(60.5f);
        h.add(0234);
        h.add(923);
        System.out.println(h); // Random order
    }
}
