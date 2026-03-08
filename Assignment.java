import java.util.Scanner;

public class Assignment {

    public void checker(int n) {
        if (n % 5 == 0 && n % 3 == 0) {
            System.out.println("zoom");
        } else if (n % 5 == 0) {
            System.out.println("zap");
        } else if (n % 3 == 0) {
            System.out.println("zip");
        } else {
            System.out.println("invalid");
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number = ");
        int a = sc.nextInt();

        Assignment c1 = new Assignment();

        c1.checker(a);

        sc.close();
    }
}
