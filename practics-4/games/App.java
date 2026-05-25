package games;
import interfaces.Game;
public class App {
    public void getStatistics(Game g) {
        System.out.println("game");
        g.start();
        g.stop();
    }
}