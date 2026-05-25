import java.util.Arrays;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Chocolate[] chocolates = {
                new Chocolate(45.5, "Twix"),
                new Chocolate(30.0, "Mars"),
                new Chocolate(55.2, "Snickers"),
                new Chocolate(25.4, "KitKat")
        };

        Time[] times = {
                new Time(12, 30, 10),
                new Time(8, 15, 5),
                new Time(12, 20, 30),
                new Time(8, 15, 1)
        };

        Employee[] employees = {
                new Employee("Alice", 500000, new Date(120, 5, 10), "INS001"),
                new Employee("Bob", 300000, new Date(121, 3, 15), "INS002"),
                new Employee("Charlie", 700000, new Date(119, 7, 20), "INS003")
        };

        System.out.println("=== Chocolates before sorting ===");
        System.out.println(Arrays.toString(chocolates));

        Sort.bubbleSort(chocolates);

        System.out.println("=== Chocolates after bubble sort ===");
        System.out.println(Arrays.toString(chocolates));

        System.out.println();

        System.out.println("=== Times before sorting ===");
        System.out.println(Arrays.toString(times));

        Sort.mergeSort(times);

        System.out.println("=== Times after merge sort ===");
        System.out.println(Arrays.toString(times));

        System.out.println();

        System.out.println("=== Employees before sorting ===");
        System.out.println(Arrays.toString(employees));

        Sort.bubbleSort(employees);

        System.out.println("=== Employees after bubble sort ===");
        System.out.println(Arrays.toString(employees));
    }
}