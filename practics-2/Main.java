import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student = new Student();
        student.input(sc);
        student.printInfo();
        int a = sc.nextInt();
        StarTriangle triangle = new StarTriangle(a);
        triangle.printTriangle();
        sc.close();
    }
}
class Student {
    String name;
    String id;
    String yearOfStudy;
    void input(Scanner sc) {
        name = sc.nextLine();
        id = sc.nextLine();
        yearOfStudy = sc.nextLine();
    }
    void printInfo() {
        System.out.println("name " + name);
        System.out.println("ID " + id);
        System.out.println("Year Of Study " + yearOfStudy);
    }
}
class StarTriangle {
    int width;
    StarTriangle(int width) {
        this.width = width;
    }
    void printTriangle() {
        for (int i = 1; i <= width; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("[*]");
            }
            System.out.println();
        }
    }
}