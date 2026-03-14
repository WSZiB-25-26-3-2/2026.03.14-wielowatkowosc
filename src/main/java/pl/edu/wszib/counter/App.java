package pl.edu.wszib.counter;

public class App {
    public static int counter = 0;

    public static final Object lock = new Object();

    static void main() {
        /*IncrementatorTool incrementatorTool = new IncrementatorTool();

        Thread t1 = new Thread(new Incrementator(incrementatorTool));
        Thread t2 = new Thread(new Incrementator(incrementatorTool));
        Thread t3 = new Thread(new Incrementator(incrementatorTool));
        Thread t4 = new Thread(new Incrementator(incrementatorTool));
        Thread t5 = new Thread(new Incrementator(incrementatorTool));*/

        Incrementator incrementator = new Incrementator();
        Thread t1 = new Thread(incrementator);
        Thread t2 = new Thread(incrementator);
        Thread t3 = new Thread(incrementator);
        Thread t4 = new Thread(incrementator);
        Thread t5 = new Thread(incrementator);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(counter);
    }
}
