import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("Almaz", 18);
        Person p2 = new Person("Zere", 19);
        Person p3 = new Person("Aibek", 20);

        Pet pet1 = new Pet("Rex", "Dog", 3);
        Pet pet2 = new Pet("Mimi", "Cat", 2);

        System.out.println("=== Person methods ===");
        System.out.println(p1);
        p1.feed();

        System.out.println("\n=== Pet methods ===");
        System.out.println(pet1);
        pet1.feed();
        pet1.play();

        System.out.println("\n=== Clone test ===");
        Person clonedPerson = p1.clone();
        Pet clonedPet = pet1.clone();

        System.out.println("Original person: " + p1);
        System.out.println("Cloned person:   " + clonedPerson);

        System.out.println("Original pet: " + pet1);
        System.out.println("Cloned pet:   " + clonedPet);

        System.out.println("\n=== Equals test ===");
        System.out.println("p1 equals clonedPerson: " + p1.equals(clonedPerson));
        System.out.println("pet1 equals clonedPet: " + pet1.equals(clonedPet));

        System.out.println("\n=== Comparable test ===");
        Person[] people = {p1, p2, p3};
        Arrays.sort(people);

        for (Person p : people) {
            System.out.println(p);
        }
    }
}