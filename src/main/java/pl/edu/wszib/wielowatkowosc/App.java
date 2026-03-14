package pl.edu.wszib.wielowatkowosc;

public class App {
    static void main() {
        /*Watek watek = new Watek(1);
        Watek watek2 = new Watek(2);
        Watek watek3 = new Watek(3);*/

        Thread watek = new Thread(new LepszyWatek(1));
        Thread watek2 = new Thread(new LepszyWatek(2));
        Thread watek3 = new Thread(new LepszyWatek(3));

        watek.start();
        watek2.start();
        watek3.start();

        System.out.println("Koniec programu !!!");
    }
}
