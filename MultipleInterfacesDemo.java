import java.util.Scanner;

public class MultipleInterfacesDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name = ");
        String name = sc.nextLine();

        AddNumbers a = new MultipleInheritance();
        CountCharaters c = new MultipleInheritance();

        a.numbers();
        c.characters(name);

    }

}

interface AddNumbers {
    void numbers();

}

interface CountCharaters {
    void characters(String name);

}

class MultipleInheritance implements AddNumbers, CountCharaters {
    public void numbers() {
        int sum = 0;
        for (int i = 0; i < 101; i++) {
            sum += i;

        }
        System.out.println("sum = " + sum);

    }

    public void characters(String name) {

        int len = name.length();
        System.out.println("The lenght is = " + len);

    }

}
