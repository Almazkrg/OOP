public class Main {
    public static void main(String[] args) {
        Person john = new Employee("John", 30, "Engineer");
        Person alice = new PhDStudent("Alice", 26, "Computer Science", "AI");
        Animal rex = new Dog("Rex", 5);
        Animal mura = new Cat("Mura", 2);
        Animal nemo = new Fish("Nemo", 1);
        john.assignPet(rex);
        PersonRegistry registry = new PersonRegistry();
        registry.addPerson(john);
        registry.addPerson(alice);
        System.out.println();
        System.out.println(registry);
        System.out.println();
        try {
            john.leavePetWith(alice);
            System.out.println(registry);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
        try {
            alice.assignPet(nemo);
            System.out.println(registry);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        Person bob = new Employee("Bob", 40, "Manager");
        registry.addPerson(bob);
        System.out.println();
        try {
            john.leavePetWith(bob);
            System.out.println(registry);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
        try {
            john.retrievePetFrom(bob);
            System.out.println(registry);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
        try {
            alice.removePet();
            alice.assignPet(mura);
            System.out.println(registry);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}