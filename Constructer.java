
public class Constructer {

    int age;
    String name;

    public void display() {
        System.out.println("name = " + name);
        System.out.println("Age = " + age);
    }

    Constructer(int age,String name)
    {

        this.age = age;
        this.name = name;

    }
    Constructer(){
        System.out.println("this is my default constructor");
    }

    public static void main(String[] args) {



        Constructer c = new Constructer(20,"devender");
        new Constructer();

        c.display();
    }
}
