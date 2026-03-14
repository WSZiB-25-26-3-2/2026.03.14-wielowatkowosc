package pl.edu.wszib.pi;

import java.util.ArrayList;
import java.util.List;

public class App2 {

    public static final List<Long> pointsInCircle = new ArrayList<>();

    static void main() throws InterruptedException {
        long timeStart = System.currentTimeMillis();
        int threads = 15;
        long allPoints = 20000000000L;
        List<Thread> threadsList = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            Thread thread = new Thread(new PointsGenerator(allPoints/threads));
            thread.start();
            threadsList.add(thread);
        }

        for (Thread thread : threadsList) {
            thread.join();
        }

        long sum = pointsInCircle.stream().mapToLong(Long::longValue).sum();
        double pi = (4 * (double)sum) / (double) allPoints;

        long timeEnd = System.currentTimeMillis();
        System.out.println("Pi: " + pi);
        System.out.println("Time elapsed = " + (timeEnd - timeStart));
    }
}
