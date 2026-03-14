package pl.edu.wszib.pi;

import java.util.Random;

public class App {

    static void main() {
        long timeStart = System.currentTimeMillis();
        int allPoints = 2000000000;
        int circlePoints = 0;
        Random random = new Random();

        for(int i = 0; i < allPoints; i++) {
            double x = random.nextDouble(-1, 1);
            double y = random.nextDouble(-1, 1);

            if(Math.sqrt(x * x + y * y) < 1) {
                circlePoints++;
            }
        }

        double pi = (4 * (double)circlePoints) / (double) allPoints;

        long timeEnd = System.currentTimeMillis();
        System.out.println("Pi = " + pi);
        System.out.println("Time elapsed = " + (timeEnd - timeStart));
    }
}
