public class DemoWrapper {
    public static void main(String[] args) {
        int a = 10;
        Integer first = a; //Auto boxing
        System.out.println(first);

        Integer anotherObject = 20;

        int a1 = anotherObject;
        System.out.println(a1);
        
    }
}
