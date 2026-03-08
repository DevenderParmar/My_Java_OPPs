class ProductTwo {
    String productName = "Nokia";

    public void show() {
        System.out.println("This is my generic product " + productName);
    }

}

class ProductId extends ProductTwo {

    int prodctId = 123;

    public void display() {
        System.out.println("This is my product id " + prodctId);
    }
}

class Warrenty extends ProductId {

    int war = 3;

    public void demo() {
        System.out.println("This is my warrenty = " + war);
    }

}

public class TestMultilevel {

    public static void main(String[] args) {

        Warrenty w = new Warrenty();
        w.demo();
        ;
        w.show();
        w.display();

    }
}
