class Parent {

    int roll ;
    String name = "rohit";

    public void show() {
        System.out.println("This is my parent show method");

    }

    // Parent(int roll)
    //  {
    //     this.roll = roll;
    //     System.out.println("THis is my rooll = "+roll);

    // }

}

class Child extends Parent {

    String name = "parmar";
    String city;

    // public void show() {
    //     System.out.println("THis is my child show method");
    //     System.out.println(super.name);
    //     System.out.println(name);

    // }


    // public void display() {
    //     System.out.println("THis is my display method");
    //     super.show();
    //     show();
    // }

    // super.show();
    // Child(int roll,String city)
    // {
    //     super(roll);
    //     this.city = city;
    //     System.out.println("THis is my city = "+city);

    // }

}
class Demo extends Child{
    public void example(){
        show();
        super.show();

    }
    public void show()
    {
        System.out.println("This is my show class in demo");

    }
}

public class SuperExample {
    public static void main(String[] args) {

        // Child c = new Child(16,"Delhi");
        Demo d = new Demo();
        d.example();
        // c.show();
        // c.display();
    }
}
