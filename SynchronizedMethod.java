class Line {
    synchronized public void getLine()
    {
        for(int i = 0;i<6;i++)
        {
            System.out.println(Thread.currentThread().getName() + " : "+i);
        }
    }
}
class Train extends Thread{

    Line a;
    Train(Line a)
    {
        this.a = a;
    }
    public void run(){
        a.getLine();
    }

}
public class SynchronizedMethod {
    public static void main(String[] args) {

        Line l = new Line();

        Train t1 = new Train(l);
        Train t2 = new Train(l);


        t1.setName("Train 1");
        t2.setName("Train 2");
        
        t1.start();
        t2.start();
        
    }
}
