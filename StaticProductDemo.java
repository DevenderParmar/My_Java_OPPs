public class StaticProductDemo {
    String productname;
    int productId;
    static String storename;
    static int productcount;
    static{
        storename = "vishal mega mart";
        productcount = 0;
        productcount ++;
        System.out.println("This is my static block");
        System.out.println(StaticProductDemo.productcount); 
    }
    
    StaticProductDemo(String productname,int productId)
    {
        this.productId = productId;
        this.productname = productname;
    }
    public void display(){
        System.out.println("The name of the product is " + productname);
        System.out.println("The id of the product is " + productId);
        System.out.println(StaticProductDemo.storename); 
        System.out.println(StaticProductDemo.productcount); 
    }


    public static void main(String[] args) {
        StaticProductDemo s1 = new StaticProductDemo("laptop",1001);
        s1.display();
        StaticProductDemo s2 = new StaticProductDemo("tv",1002);
        s2.display();
    }
}
