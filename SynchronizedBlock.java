class Table{
    void printTable(int n)
    {
        System.out.println("i am in the pritntable method");

        synchronized(this)
        {
            for(int i = 1;i <= 10;i++)
            {
                System.out.println(i*n);
            }
            System.out.println();
        }
    }
}
class Mythread1 extends Thread{

    Table t;
    Mythread1(Table t)
    {
        this.t = t;
    }
    public void run()
    {
        t.printTable(5);
    }

}
class Mythread2 extends Thread{

    Table t;
    Mythread2(Table t)
    {
        this.t = t;
    }
    public void run()
    {
        t.printTable(100);
    }

}


public class SynchronizedBlock {

    public static void main(String[] args) {

        Table t = new Table();
        Mythread1 m  = new Mythread1(t);
        Mythread2 n = new Mythread2(t);

        m.start();
        n.start();
        
    }
}
