package people;
import interfaces.CanHavePizza;
import interfaces.CanHaveParty;
import interfaces.CanHaveRetake;
import interfaces.Movable;
public class Student extends Person implements CanHavePizza, CanHaveRetake, CanHaveParty, Movable {
    private int gpa;
    public Student(String name, int gpa) {
        super(name);
        this.gpa = gpa;
    }
    public int getGpa() {
        return gpa;
    }
    @Override
    public void eatPizza() {
        System.out.println(name + " eat pizza");
    }

    @Override
    public void move() {
        System.out.println(name + " is moving");
    }

    @Override
    public void dance() {
        System.out.println(name + " is dancing");
    }

    @Override
    public void retakeExam() {
        System.out.println(name + " is taking retake exam");
    }
}