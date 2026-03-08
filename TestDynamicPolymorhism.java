class PaymentDemo {

    void pay(int amount) {

        System.out.println("This is my payment = " + amount);
    }
}

class Upi extends PaymentDemo {

    void pay(int amount) {
        System.out.println("This is my upi payment = " + amount);
    }

}

class Cash extends PaymentDemo {


    void pay(int amount) {
        System.out.println("This is my cash payment = " + amount);
    }

}
class CreditCard extends PaymentDemo{
    void pay(int amount) {
        System.out.println("This is my credit card payment = " + amount);
    }

}

public class TestDynamicPolymorhism {
    public static void main(String[] args) {
        PaymentDemo p = new Upi();
        PaymentDemo p2 = new Cash();
        PaymentDemo p3 = new CreditCard();
        p.pay(34);
        p2.pay(49);
        p3.pay(82);
        

    }
}
