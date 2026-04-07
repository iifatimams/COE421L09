package lab9;

import java.util.Random;

public class Friend implements Observer {

    private String name;
    private UI ui;
    private Random random = new Random();

    public Friend(String name, UI ui, Eren eren) {
        this.name = name;
        this.ui = ui;
        eren.addObserver(this);
    }

    @Override
    public void update(int energy) {
        // 50% probability to print a safety message
        if (random.nextBoolean()) {
            ui.print("[" + name + "] Eren, please be safe!");
        }

        // If Eren's energy is less than 20, always print this
        if (energy < 20) {
            ui.print("[" + name + "] Rage, rage against the dying of the light!");
        }
    }
}