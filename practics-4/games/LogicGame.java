package games;
import interfaces.Game;
public class LogicGame implements Game {
    @Override
    public void start() {
        System.out.println("started");
    }
    @Override
    public void stop() {
        System.out.println("stopped");
    }
}