interface Vehicle {
    void start();

    default void stop() {
        System.out.println("vehicle stop");
    }
    default void same(){
        System.out.println("Its a same method in vehicle interface");
    }
}

class Car implements Vehicle {
    public void start() {
        System.out.println("car starts with key");
    }
}

interface Greeting {
    void salam();
    void namaste();
    void hello();
    
    default void satShriAkaal(){
        System.out.println("SAT SHRI AKAAL!!");
    }
    default void holaAmigo(){
        System.out.println("Mucho gusto");
    }
    default void  same(){
        System.out.println("Its a same method in Greeting interface");
    }

}

class IndianGreeting implements Greeting {

    public void salam() {
        System.out.println("Salam!");
    }

    public void namaste() {
        System.out.println("Namaste!");
    }

    public void hello() {
        System.out.println("Hello!");
    }
}

public class FunctionalInterface {
    public static void main(String[] args) {

        Car oj = new Car();
        oj.start();
        oj.stop();

        System.out.println();

        IndianGreeting g = new IndianGreeting();
        g.salam();
        g.namaste();
        g.hello();
        g.satShriAkaal();
        g.holaAmigo();
    }
}