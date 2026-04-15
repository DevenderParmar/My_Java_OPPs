public class ExampleThread extends Thread{
    public void run() {
        System.out.println("this is the run method");
    }

    public static void main(String[] args) {

        ExampleThread e = new ExampleThread();
        ExampleThread e2 = new ExampleThread();
        ExampleThread e3= new ExampleThread();
        e.start();
        e2.start();
        e3.start();
        
    }
}
interface Runnable{
    public void show();
    
}