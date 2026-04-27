package Engine;

import Story.WorldController;

public class Game {
    private Start start;
    private WorldController worldController;
    private boolean isRunning = true;

    public Game() {
        start = new Start();
        worldController = new WorldController(start);
    }

    public void start() {
        // Start story adventure
        worldController.startAdventure();

    }

    public void setIsRunning(boolean running) {
        this.isRunning = running;
    }

    public boolean getIsRunning() {
        return isRunning;
    }

    public Start getStart() {
        return start;
    }

    public WorldController getWorldController() {
        return worldController;
    }
}

