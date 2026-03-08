public class DemoEncapsulatoin {

    private int age;

    public int getage()
    {
        return age;
    }
    public void setage(int age)
    {
        this.age = age;
    }



    public static void main(String[] args) {
        DemoEncapsulatoin d = new DemoEncapsulatoin();
        d.setage(12);
        int a = d.getage();
        System.out.println(a);
        
    }
    
}
