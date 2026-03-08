abstract class Shapes { // Abstract class declaration
    // abstract int a; // A variable cannot be abstract in nature

    int a;
    static int b;

    public void show() { // Concrete method
        System.out.println("This is my show method in abstract class");
    }

    abstract void display();

    // abstract Shapes() // constructor cant be abstract in nature.

    static {
        b = 1;

    }

    Shapes(int a) {
        this.a = a;
    }

}

abstract class Circle extends Shapes {

    Circle(int x) {

        super(x);
    }

    // void show() {
    //     System.out.println("THis is the show method in circle class using super");
    //     super.show();
    // }

    abstract void display();
}

class Demo extends Circle {
    Demo(int a) {
        super(a);

    }

    void s(){
        System.out.println("THis is my show method in demo class");
        super.show();

    }
    
    void display() {
        System.out.println("This is my display method of the Demo class");
    }

}

public class AbstractExample {

    public static void main(String[] args) {

        // Shapes s = new Shapes(); //we cannot create the object of he abstract calss
        // Cannot instantiate the type Shapes

        Demo d = new Demo(5);
        d.display();
        // Shapes s = new Demo(3);

        // d.show();
    }
}
