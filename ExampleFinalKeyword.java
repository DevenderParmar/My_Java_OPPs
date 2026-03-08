public class ExampleFinalKeyword {
    final int a;
    final static int MAX = 100;

    ExampleFinalKeyword(int b) {
        {
            a = b;
        }
    }

    final 


    public static void main(String[] args) {
        // ExampleFinalKeyword e = new ExampleFinalKeyword(2);
        // System.out.println(ExampleFinalKeyword.MAX);
        Test t = new Test(10);
        t.display();
        




        
    }
}

class Testable {
    final int a;
    final static int MAX = 100;

    Testable(int b) {
        {
            a = b;
        }
    }

    final void display() {
        System.out.println("Thsi is my final display method");
    }

}

class Test extends Testable {

    Test(int b) {
        super(b);

    }
    // public void display() Final method cannot be override.
    // {

    // }

}
