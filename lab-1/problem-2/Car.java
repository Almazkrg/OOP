
public class Car {

    enum CarType {
        SEDAN, SUV, HATCHBACK
    }

    static int totalCars = 0;

    final int id;
    private final String model;

    static final double WHEEL_COUNT = 4;
    {
        id = ++totalCars; 
    }
    public Car(String model) {
        this.model = model; 
    }

    public void drive() {
        System.out.println(model + " is driving");
    }

    public void drive(int speed) {
        System.out.println(model + " is driving at " + speed + " km/h");
    }

    @Override
    public String toString() {
        return "Car{id=" + id + ", model='" + model + "', totalCars=" + totalCars + "}";
    }

    public static void main(String[] args) {
        Car car1 = new Car("Toyota");
        Car car2 = new Car("BMW");

        car1.drive();           
        car2.drive(120);       

        System.out.println(car1); 
        System.out.println("Wheels per car: " + Car.WHEEL_COUNT); 
        System.out.println("Total cars: " + Car.totalCars);       
    }
}