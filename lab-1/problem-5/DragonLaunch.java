import java.util.Vector;

enum Gender {
    BOY, GIRL
}

class Person {
    private String name;
    private Gender gender;

    public Person(String name, Gender gender) {
        this.name = name;
        this.gender = gender;
    }

    public Gender getGender() { return gender; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name + "(" + (gender == Gender.BOY ? "B" : "G") + ")";
    }
}
public class DragonLaunch {
    private Vector<Person> prisoners = new Vector<>();

    public void kidnap(Person p) {
        prisoners.add(p);
        System.out.println(p + " was kidnapped. Line: " + prisoners);
    }

    public int willDragonEatOrNot() {
        int i = 0;
        while (i < prisoners.size() - 1) {
            if (prisoners.get(i).getGender() == Gender.BOY &&
                prisoners.get(i + 1).getGender() == Gender.GIRL) {
                prisoners.remove(i + 1);
                prisoners.remove(i);
                if (i > 0) i--; 
            } else {
                i++;
            }
        }
        return prisoners.size();
    }

    public static void main(String[] args) {
        System.out.println("=== Test 1: BBGG => 0 left ===");
        DragonLaunch dl1 = new DragonLaunch();
        dl1.kidnap(new Person("Student1", Gender.BOY));
        dl1.kidnap(new Person("Student2", Gender.BOY));
        dl1.kidnap(new Person("Student3", Gender.GIRL));
        dl1.kidnap(new Person("Student4", Gender.GIRL));
        int left1 = dl1.willDragonEatOrNot();
        System.out.println("Remaining: " + dl1.prisoners);
        System.out.println("Dragon will " + (left1 == 0 ? "NOT eat (no students left!)" : "eat " + left1 + " students"));

        System.out.println("\n=== Test 2: GBGB => 2 left ===");
        DragonLaunch dl2 = new DragonLaunch();
        dl2.kidnap(new Person("Student1", Gender.GIRL));
        dl2.kidnap(new Person("Student2", Gender.BOY));
        dl2.kidnap(new Person("Student3", Gender.GIRL));
        dl2.kidnap(new Person("Student4", Gender.BOY));
        int left2 = dl2.willDragonEatOrNot();
        System.out.println("Remaining: " + dl2.prisoners);
        System.out.println("Dragon will " + (left2 == 0 ? "NOT eat!" : "eat " + left2 + " students"));

        System.out.println("\n=== Test 3: BGGB => 0 left ===");
        DragonLaunch dl3 = new DragonLaunch();
        dl3.kidnap(new Person("Student1", Gender.BOY));
        dl3.kidnap(new Person("Student2", Gender.GIRL));
        dl3.kidnap(new Person("Student3", Gender.GIRL));
        dl3.kidnap(new Person("Student4", Gender.BOY));
        int left3 = dl3.willDragonEatOrNot();
        System.out.println("Remaining: " + dl3.prisoners);
        System.out.println("Dragon will " + (left3 == 0 ? "NOT eat!" : "eat " + left3 + " students"));
    }
}