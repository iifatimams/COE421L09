package lab9;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Eren implements Runnable {

    private int energy;
    private UI ui;
    private List<Observer> observers = new ArrayList<>();
    private Random random = new Random();

    public Eren(int energy, UI ui) {
        this.energy = energy;
        this.ui = ui;
        Thread thread = new Thread(this);
        thread.start();
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(energy);
        }
    }

    @Override
    public void run() {
        while (energy > 0) {
            // Wait a random number of seconds between 5 and 10 before transforming
            int waitTime = 5 + random.nextInt(6); // 5 to 10 seconds
            try {
                Thread.sleep(waitTime * 1000L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            if (energy <= 0) break;

            // Transform into Titan
            energy -= 5;
            ui.print("\n[EREN] Eren has transformed into a Titan! Current energy: " + energy);
            notifyObservers();

            // Stay as Titan for 10 seconds
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            if (energy > 0) {
                ui.print("[EREN] Eren has reverted back to human form.");
            }
        }

        ui.print("\n[EREN] Eren's energy has reached 0. He can no longer transform.");
    }
}