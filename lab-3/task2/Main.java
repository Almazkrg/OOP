public class Main {
    public static void main(String[] args) {

        Moveable car = new Car("Toyota");
        car.move();

        Flyable bird = new Bird("Eagle");
        bird.move();
        bird.fly();

        Flyable plane = new Airplane("Boeing 747");
        plane.move();
        plane.fly();
    }
}