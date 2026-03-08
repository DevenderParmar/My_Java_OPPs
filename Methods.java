/*If a method has same name we can differentiate it on the bases of different return type 
or using different number of paramters or different types of parameters */
public class Methods {

    int side = 10;
    int lenght, breath;
    double rad;

    public void area() {
        int a = side * side;

        System.out.println("area of sqaure = " + a);

    }

    public void area(int x, int y) {
        lenght = x;
        breath = y;

        int b = lenght * breath;
        System.out.println("Area of rectangle = " + b);
        System.out.println();
    }

    public double area(double r) {
        rad = r;
        return 3.14 * rad * rad;

    }

    public static void main(String[] args) {

        Methods m = new Methods();


        double ans = m.area(5.0);
        System.out.println(ans);
        m.area();
        m.area(2,3 );

    }

}
