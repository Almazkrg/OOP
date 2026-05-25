import java.util.Arrays;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Alice", 500000, new Date(120, 5, 10), "INS001");
        Employee e2 = new Employee("Bob", 300000, new Date(121, 3, 15), "INS002");
        Employee e3 = new Employee("Charlie", 700000, new Date(119, 7, 20), "INS003");

        Manager m1 = new Manager("David", 800000, new Date(118, 1, 5), "INS004", 100000);
        Manager m2 = new Manager("Eva", 800000, new Date(117, 11, 1), "INS005", 150000);

        m1.addEmployee(e1);
        m1.addEmployee(e2);

        m2.addEmployee(e2);
        m2.addEmployee(e3);

        System.out.println("=== toString test ===");
        System.out.println(e1);
        System.out.println(m1);

        System.out.println("\n=== equals test ===");
        Employee e1Copy = new Employee("Alice", 500000, new Date(120, 5, 10), "INS001");
        System.out.println("e1 equals e1Copy: " + e1.equals(e1Copy));
        System.out.println("e1 equals e2: " + e1.equals(e2));

        System.out.println("\n=== compareTo test ===");
        System.out.println("e1 compareTo e2: " + e1.compareTo(e2)); // positive
        System.out.println("m1 compareTo m2: " + m1.compareTo(m2)); // compare by salary, then bonus

        Employee[] arr = {e1, e2, e3, m1, m2};

        System.out.println("\n=== sort by natural order (salary / bonus) ===");
        Arrays.sort(arr);
        for (Employee e : arr) {
            System.out.println(e);
        }

        System.out.println("\n=== sort by name ===");
        Arrays.sort(arr, new NameComparator());
        for (Employee e : arr) {
            System.out.println(e);
        }

        System.out.println("\n=== sort by hire date ===");
        Arrays.sort(arr, new HireDateComparator());
        for (Employee e : arr) {
            System.out.println(e);
        }

        System.out.println("\n=== clone test ===");
        Employee clonedEmployee = e1.clone();
        Manager clonedManager = m1.clone();

        System.out.println("Original employee: " + e1);
        System.out.println("Cloned employee:   " + clonedEmployee);

        System.out.println("Original manager: " + m1);
        System.out.println("Cloned manager:   " + clonedManager);

        clonedManager.addEmployee(new Employee("Frank", 250000, new Date(122, 2, 2), "INS006"));

        System.out.println("\nAfter changing cloned manager team:");
        System.out.println("Original manager team size: " + m1.getTeam().size());
        System.out.println("Cloned manager team size:   " + clonedManager.getTeam().size());
    }
}