
class Test {
    synchronized void waitmethod() {
        try {
            System.out.println("Thread waiting");
            wait();
            System.out.println("thread has resumed");
        } catch (Exception e) {
            System.out.println("Exception happened");

        }
    }

    synchronized void notifyMe(){
        System.out.println("THread is notifying");
        notify();

    }
}
class ThreadMe extends Thread
{
    Test t;
    ThreadMe(Test t)
    {
        this.t = t;
    }

    public void run()
    {
        t.waitmethod();
    }
}
class ThreadMe2 extends Thread
{
    Test t;
    ThreadMe2(Test t)
    {
        this.t = t;
    }

    public void run()
    {
        t.notifyMe();
    }
}
public class InterThread {
    public static void main(String[] args) {

        Test t = new Test();
        ThreadMe m = new ThreadMe(t);
        ThreadMe2 n = new ThreadMe2(t);

        m.start();
        n.start();
    }
}
