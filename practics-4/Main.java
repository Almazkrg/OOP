import animals.Cat;
import people.Student;
import games.App;
import games.LogicGame;
import games.MemoryGame;
import power.PowerSocket;
import devices.IPhone;
import restaurant.Restaurant;
import comparators.GpaComparator;
public class Main {
    public static void main(String[] args) {
        Restaurant dodo = new Restaurant();
        Cat cat = new Cat();
        Student student = new Student("NO_name", 3);
        dodo.servePizza(cat);
        student.retakeExam();
        App app = new App();
        LogicGame st = new LogicGame();
        MemoryGame sp = new MemoryGame();
        app.getStatistics(st);
        app.getStatistics(sp);
        System.out.println();
        Student s1 = new Student("Almaz", 4);
        Student s2 = new Student("Bek", 2);
        GpaComparator comp = new GpaComparator();
        System.out.println(comp.compare(s1, s2));
    }
}