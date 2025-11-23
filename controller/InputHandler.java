package controller;

import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Random;

public class InputHandler {
    private final TrafficController controller;
    private final Random random;

    public InputHandler(TrafficController controller) {
        this.controller = controller;
        this.random = new Random();
    }

    public void handleInput(HashSet<Integer> activeKeys) {
        if (activeKeys.contains(KeyEvent.VK_ESCAPE)) {
            System.exit(0);
        }
        if (activeKeys.contains(KeyEvent.VK_DOWN)) {
            controller.trySpawnCar(0);
        }
        if (activeKeys.contains(KeyEvent.VK_UP)) {
            controller.trySpawnCar(1);
        }
        if (activeKeys.contains(KeyEvent.VK_RIGHT)) {
            controller.trySpawnCar(2);
        }
        if (activeKeys.contains(KeyEvent.VK_LEFT)) {
            controller.trySpawnCar(3);
        }
        if (activeKeys.contains(KeyEvent.VK_R)) {
            controller.trySpawnCar(random.nextInt(controller.getSpawnPointCount()));
        }
    }
}