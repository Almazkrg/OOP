package power;
import interfaces.Pluggable;
public class PowerSocket {
    public boolean charge(Pluggable p) {
        System.out.println("PowerSocket");
        return true;
    }
}