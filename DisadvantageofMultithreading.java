class Printer implements Runnable{
    public void run()
    {
        String name = Thread.currentThread().getName();
        System.out.println(name + "printing staarted");
        for(int i = 1; i<=5; i++)
        [
    System.out.println(name + "is printing");

    }
}
public class DisadvantageofMultiThreading {
    public static void main(String[] args) {
        printer p = new printer();
        Thread t1 = newPrinter();
        Thread t1 = new Thread(p);
        Thread t2 = new Thread(p);
        Thread t3 = new Thread(P);
        t1.setName("Chaitanya");
        t2.
    }
}