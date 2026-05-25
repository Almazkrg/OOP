package people;
public class Person {
    protected String name;
    public Person(String name) {
        this.name = name;
    }
    public void breathe() {
        System.out.println(name + " breathing");
    }
    public void move() {
        System.out.println(name + " moving");
    }
    public String getName() {
        return name;
    }
}