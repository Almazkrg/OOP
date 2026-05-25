package games;
import interfaces.IGame;
public class MemoryGame implements IGame {
    @Override
    public void start() {
        System.out.println("game started");
    }
    @Override
    public void stop() {
        System.out.println("game stopped");
    }
    @Override
    public void pause() {
        System.out.println("game paused");
    }
}