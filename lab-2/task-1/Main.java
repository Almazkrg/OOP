import parta.*;
import partb.*;
import partc.*;
import java.util.HashSet;
public class Main {
    public static void main(String[] args) {

        // Part a
        Shape3D cylinder = new Cylinder(3, 5);
        Shape3D sphere = new Sphere(4);
        Shape3D cube = new Cube(2);
        System.out.println("=== Part A: 3D Shapes ===");
        System.out.println("Cylinder volume: " + cylinder.volume());
        System.out.println("Cylinder surface area: " + cylinder.surfaceArea());
        System.out.println("Sphere volume: " + sphere.volume());
        System.out.println("Sphere surface area: " + sphere.surfaceArea());
        System.out.println("Cube volume: " + cube.volume());
        System.out.println("Cube surface area: " + cube.surfaceArea());

        // Part b
        Book book = new Book("Java Basics", "John Smith", 2020, 350);
        DVD dvd = new DVD("Inception", "Christopher Nolan", 2010, 148);
        Magazine magazine = new Magazine("Science Weekly", "Editorial Team", 2024, 12);
        System.out.println("\n=== Part B: Library System ===");
        System.out.println(book);
        System.out.println(dvd);
        System.out.println(magazine);

        // Part c
        Student s1 = new Student("Almaz", 18, "S001");
        Student s2 = new Student("Almaz", 18, "S001");
        Student s3 = new Student("Aruzhan", 19, "S002");
        HashSet<Student> students = new HashSet<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        System.out.println("\n=== Part C: HashSet Test ===");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("Set size: " + students.size());
    }
}