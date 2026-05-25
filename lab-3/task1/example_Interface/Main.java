public class Main {
    public static void main(String[] args) {
        Movable m1 = new Bird("Eagle");
        Movable m2 = new Car("Toyota");
        Movable m3 = new Robot("R2D2");

        m1.move();
        m2.move();
        m3.move();
    }
}