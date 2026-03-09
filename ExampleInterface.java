public class ExampleInterface {
    public static void main(String[] args) {
        
        Aone a = new Aone();
        Demo d = new Aone();
        d.display();
        a.display();
        a.show();
        
    }
}
interface Demo{
    int a = 10; // All the variables defined inside the interface they will be (PUBLIC STATIC FINAL  in nature)

    abstract void display();
    abstract void show();

    static void test()
    {
        System.out.println("this is my static method");

    }

}

class Aone implements Demo{

    public void display(){
        System.out.println("hello world`");
    }
    public void show(){
        System.out.println( "hi class");
    }

}


