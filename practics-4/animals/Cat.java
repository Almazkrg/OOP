package animals;
import interfaces.CanHavePizza;
public class Cat extends Animal implements CanHavePizza {
    @Override
    public void eatPizza() {
        System.out.println("Cat eats pizza");
    }
}