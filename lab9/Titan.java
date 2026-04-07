package lab9;

import java.util.Random;

public class Titan implements Observer {

    private String name;
    private UI ui;
    private Random random = new Random();

    public Titan(String name, UI ui, Eren eren) {
        this.name = name;
        this.ui = ui;
        eren.addObserver(this);
    }

    @Override
    public void update(int energy) {
        // 50% probability to attack
        if (random.nextBoolean()) {
            ui.print("[" + name + "] Attacks Eren!");
        }

        // If Eren's energy is greater than 40
        if (energy > 40) {
            ui.print("[" + name + "] Now we got problems, and I don't think we can solve 'em");
        }
    }
}