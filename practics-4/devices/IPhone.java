package devices;

import interfaces.SellableAndPluggable;
import interfaces.Pluggable;

public class IPhone extends Device implements SellableAndPluggable, Pluggable {

    public void call() {
        System.out.println("iPhone is making a call");
    }

}