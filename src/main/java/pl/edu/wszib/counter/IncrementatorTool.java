package pl.edu.wszib.counter;

public class IncrementatorTool {
    synchronized public void increment() {
        App.counter++;
    }
}
