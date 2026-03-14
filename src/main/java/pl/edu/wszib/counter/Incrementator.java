package pl.edu.wszib.counter;

public class Incrementator implements Runnable {

    /*private IncrementatorTool incrementatorTool;

    public Incrementator(IncrementatorTool incrementatorTool) {
        this.incrementatorTool = incrementatorTool;
    }*/

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            //incrementatorTool.increment();
            increment();
        }
    }

    private synchronized void increment() {
        App.counter++;
    }
}
