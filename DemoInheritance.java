public class DemoInheritance {



    public static void main(String[] args) {

        Earth e = new Earth();
        Universe u = new Universe();
        u.show();
        
        e.name = "rohit";
        e.show();
        e.display();
        
        
    }
}

// Parent class

class Universe{
    String name;
    public void show()
    {
        System.out.println("this is my universe");

    }


}

// Child class
class Earth extends Universe{
    public void display(){
        System.out.println("this is my earth " + name);

    }

}