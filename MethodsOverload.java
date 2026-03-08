public class MethodsOverload {
    public static void main(float n) {
        System.out.println("this is my first method = " + n);
    }

    public static void main(String s) {
        System.out.println("This is my second method = " + s);
    }

    public static void main(String[] args) {
        main("rohit");
        main(5.3f);
    }
}
