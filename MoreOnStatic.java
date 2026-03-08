public class MoreOnStatic {

    static int x;
    int y;
    static {
        x = 0;
    }

    void display() {
        System.out.println("this is my non static method");

    }

    static int prouct(int price) {
        if (price >= 5000) {
            return (int) (price * 0.05);
        } else {
            return (int) (price * 0.04);

        }

    }

    public static void main(String[] args) {
        int x = prouct(6000);
        int y = prouct(4000);

        MoreOnStatic m = new MoreOnStatic();
        m.display();
        System.out.println(x);
        System.out.println(y);

    }
}
