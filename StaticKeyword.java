public class StaticKeyword {

    String name;
    int roll;
    static String college = "KCCITM";

    public void display(String n, int r) {
        name = n;
        roll = r;
        
        System.out.println();
        System.out.println("he name of the studnet is = " + name + " \n The college name is = " + college);
        System.out.println("The roll no = " + roll);
        System.out.println();
        System.out.println(StaticKeyword.college);
    }
    public static void main(String[] args) {
        StaticKeyword s = new StaticKeyword();
        StaticKeyword s1 = new StaticKeyword();
        StaticKeyword s2 = new StaticKeyword();
        StaticKeyword s3 = new StaticKeyword();
        StaticKeyword s4 = new StaticKeyword();



        System.out.println(StaticKeyword.college);


        s.display("rohit",16);
        s1.display("devender", 17);
        s2.display("lakshay", 21);
        s3.display("akash", 8);
        s4.display("mayank", 59);
    }
}
