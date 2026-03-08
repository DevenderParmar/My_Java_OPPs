public class FinalOverload {
    int a;
    int b;


    final public void display(int x)
    {
        a = x;
        System.out.println("This value of the first number is = "+ a);

    }
    public void display(int a , int b)
    {
        int c = a*b;
        System.out.println("The result is "+c);
    }

    public static void main(String[] args) {
        FinalOverload f = new FinalOverload();
        f.display(10);
        f.display(5,3);

    }
}
