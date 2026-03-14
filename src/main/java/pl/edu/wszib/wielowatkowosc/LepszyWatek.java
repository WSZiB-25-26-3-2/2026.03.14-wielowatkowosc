package pl.edu.wszib.wielowatkowosc;

public class LepszyWatek implements Runnable {

    private int threadNo;

    public LepszyWatek(int threadNo) {
        this.threadNo = threadNo;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            System.out.println("Thread: " + this.threadNo + " i: " + i);
        }
    }
}
