public class Main {
    public static void main(String[] args) {
        Employee e1 = new Developer("Alice", 5000);
        Employee e2 = new Manager("Bob", 7000);
        e1.showInfo();
        e1.work();
        e2.showInfo();
        e2.work();
    }
}