import java.util.*;
public class Main {

    private static void demoProblem1() {
        System.out.println("Problem 1");

        Animal a1 = new Animal("Unknown_Animal");
        System.out.println(a1);
        a1.sound();
        a1.eat();

        System.out.println();

        Animal a2 = new Cat("Murka", 2); 
        System.out.println(a2);
        a2.sound();     
        a2.eat();       
        ((Cat) a2).eat("fish"); 

    }

    private static void runProblem2Menu() {
        System.out.println("Problem 2");

        HashSet<Person> people = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1) Add Person");
            System.out.println("2) Add Student");
            System.out.println("3) Add Staff");
            System.out.println("4) Print all");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    Person p = readPerson(sc);
                    if (people.add(p)) System.out.println("Added: " + p);
                    else System.out.println("This person already exists ");
                }
                case "2" -> {
                    Student s = readStudent(sc);
                    if (people.add(s)) System.out.println("Added: " + s);
                    else System.out.println("This person already exists ");
                }
                case "3" -> {
                    Staff st = readStaff(sc);
                    if (people.add(st)) System.out.println("Added: " + st);
                    else System.out.println("This person already exists ");
                }
                case "4" -> {
                    if (people.isEmpty()) {
                        System.out.println("No persons added yet ");
                    } else {
                        System.out.println("All_persons" + people.size());
                        for (Person p : people) {
                            System.out.println(p);
                        }
                    }
                }
                case "0" -> {
                    System.out.println("By");
                    return;
                }
                default -> System.out.println("Wrong option");
            }
        }
    }

    private static Person readPerson(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Address: ");
        String address = sc.nextLine().trim();
        return new Person(name, address);
    }

    private static Student readStudent(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Address: ");
        String address = sc.nextLine().trim();
        System.out.print("Program: ");
        String program = sc.nextLine().trim();
        System.out.print("Year: ");
        int year = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Fe: ");
        double fee = Double.parseDouble(sc.nextLine().trim());
        return new Student(name, address, program, year, fee);
    }

    private static Staff readStaff(Scanner sc) {
        System.out.print("Name ");
        String name = sc.nextLine().trim();
        System.out.print("Address ");
        String address = sc.nextLine().trim();
        System.out.print("School ");
        String school = sc.nextLine().trim();
        System.out.print("Pay ");
        double pay = Double.parseDouble(sc.nextLine().trim());
        return new Staff(name, address, school, pay);
    }

    public static void main(String[] args) {
        demoProblem1();

        runProblem2Menu();
    }
}


class Animal {
    protected String name;

    public Animal() {
        this.name = "NoName";
    }

    public Animal(String name) {
        this.name = name;
    }

    public void sound() {
        System.out.println(name + " makes some sound");
    }

    public void eat() {
        System.out.println(name + " eats food");
    }

    public void eat(int times) {
        System.out.println(name + " eats " + times + " times");
    }

    @Override
    public String toString() {
        return "Animal " + name;
    }
}

class Cat extends Animal {
    private int age;

    public Cat() {
        super();
        this.age = 0;
    }

    public Cat(String name, int age) {
        super(name);
        this.age = age;
    }

    @Override
    public void sound() {
        System.out.println(name + " says: Meow");
    }

    @Override
    public void eat() {
        System.out.println(name + " eats like a cat");
    }

    public void eat(String food) {
        System.out.println(name + " eats " + food);
    }

    @Override
    public String toString() {
        return "name=" + name + ", age=" + age;
    }
}

class Person {
    private String name;
    private String address;

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }

    public String getAddress() { return address; }

    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return "Person name=" + name + ",address=" + address;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person other)) return false;
        return Objects.equals(name, other.name) && Objects.equals(address, other.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }
}

class Student extends Person {
    private String program;
    private int year;
    private double fee;

    public Student(String name, String address, String program, int year, double fee) {
        super(name, address);
        this.program = program;
        this.year = year;
        this.fee = fee;
    }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    @Override
    public String toString() {
        return "Student " + super.toString() +
                ",program=" + program +
                ",year=" + year +
                ",fee=" + fee;
    }
}

class Staff extends Person {
    private String school;
    private double pay;

    public Staff(String name, String address, String school, double pay) {
        super(name, address);
        this.school = school;
        this.pay = pay;
    }

    public String getSchool() { return school; }
    public void setSchool(String school) { this.school = school; }

    public double getPay() { return pay; }
    public void setPay(double pay) { this.pay = pay; }

    @Override
    public String toString() {
        return "Staff " + super.toString() +
                ",school=" + school +
                ",pay=" + pay;
    }
}