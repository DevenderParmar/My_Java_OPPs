public class ConstructorChaining {

    int lenght,breadth,height,volume;


    ConstructorChaining()
    {
        this(7);
    }
    ConstructorChaining(int lenght)
    {
        this(lenght, 10);
        System.out.println("hi dev");
        
    }
    ConstructorChaining(int lenght,int breadth)

    {
        this(lenght,breadth,9);
        System.out.println("hello world");

    }
    ConstructorChaining(int lenght,int breadth,int height)
    {
        this.lenght = lenght;
        this.breadth = breadth;
        this.height = height;
        volume = lenght*breadth*height;  
        System.out.println("hi class");

    }

    
    public void show()
    {
        System.out.println("the length = "+lenght);
        System.out.println("the breadth = "+ breadth);
        System.out.println("the height = "+height);
    }
    public static void main(String[] args) {
        ConstructorChaining c = new ConstructorChaining();
        c.show();

        
    }
}
