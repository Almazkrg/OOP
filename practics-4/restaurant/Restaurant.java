package restaurant;
import interfaces.CanHavePizza;
import people.Person;
public class Restaurant {
    public boolean servePizza(CanHavePizza eater) {
        eater.eatPizza();
        if (eater instanceof Person) {
            System.out.println("Restaurant");
        }
        return true;
    }
}