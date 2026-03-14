package pl.edu.wszib.pi;

import java.util.Random;

public class PointsGenerator implements Runnable {

    private long allPoints;

    public PointsGenerator(long allPoints) {
        this.allPoints = allPoints;
    }

    @Override
    public void run() {
        Random random = new Random();
        long circlePoints = 0;
        for(long i = 0; i < allPoints; i++) {
            double x = random.nextDouble(-1, 1);
            double y = random.nextDouble(-1, 1);

            if(Math.sqrt(x * x + y * y) < 1) {
                circlePoints++;
            }
        }

        synchronized (App2.pointsInCircle) {
            App2.pointsInCircle.add(circlePoints);
        }

    }
}
