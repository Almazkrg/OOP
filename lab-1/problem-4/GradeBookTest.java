import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private String name;
    private int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + id + "}";
    }
}

class Course {
    private String name;
    private String description;
    private int credits;
    private String[] prerequisites;

    public Course(String name, String description, int credits, String... prerequisites) {
        this.name = name;
        this.description = description;
        this.credits = credits;
        this.prerequisites = prerequisites;
    }

    public Course(String name, String description, int credits) {
        this(name, description, credits, new String[0]);
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getCredits() { return credits; }
    public String[] getPrerequisites() { return prerequisites; }

    @Override
    public String toString() {
        return "Course{name='" + name + "', description='" + description +
               "', credits=" + credits + "}";
    }
}

class GradeBook {
    private Course course;
    private List<Student> students;
    private List<Integer> grades;

    public GradeBook(Course course) {
        this.course = course;
        this.students = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    public void addStudent(Student student, int grade) {
        students.add(student);
        grades.add(grade);
    }

    public void displayMessage() {
        System.out.println("Welcome to the grade book for " +
                course.getName() + " " + course.getDescription() + "!");
    }

    public void displayGradeReport() {
        if (students.isEmpty()) {
            System.out.println("No students enrolled.");
            return;
        }

        double average = determineClassAverage();
        int[] minMax = determineMinMax(); 
        Student minStudent = students.get(minMax[2]);
        Student maxStudent = students.get(minMax[3]);

        System.out.printf("Class average is %.2f. Lowest grade is %d (Student %s, id: %d).%n",
                average, minMax[0], minStudent.getName(), minStudent.getId());
        System.out.printf("Highest grade is %d (Student %s, id:%d).%n",
                minMax[1], maxStudent.getName(), maxStudent.getId());

        System.out.println("\nGrades distribution:");
        outputBarChart();
    }

    public double determineClassAverage() {
        if (grades.isEmpty()) return 0.0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.size();
    }

    private int[] determineMinMax() {
        int minGrade = grades.get(0), maxGrade = grades.get(0);
        int minIdx = 0, maxIdx = 0;
        for (int i = 1; i < grades.size(); i++) {
            if (grades.get(i) < minGrade) { minGrade = grades.get(i); minIdx = i; }
            if (grades.get(i) > maxGrade) { maxGrade = grades.get(i); maxIdx = i; }
        }
        return new int[]{minGrade, maxGrade, minIdx, maxIdx};
    }

    public void outputBarChart() {
        int[] buckets = new int[11]; 
        for (int g : grades) {
            if (g == 100) buckets[10]++;
            else buckets[g / 10]++;
        }

        String[] labels = {"00-09", "10-19", "20-29", "30-39", "40-49",
                           "50-59", "60-69", "70-79", "80-89", "90-99", "100"};
        for (int i = 0; i < labels.length; i++) {
            System.out.print(labels[i] + ": ");
            for (int j = 0; j < buckets[i]; j++) System.out.print("*");
            System.out.println();
        }
    }

    @Override
    public String toString() {
        return "GradeBook{course=" + course.getName() + ", students=" + students.size() + "}";
    }
}

public class GradeBookTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Course course = new Course("CS101", "Object-oriented Programming and Design", 3);
        GradeBook gradeBook = new GradeBook(course);

        gradeBook.displayMessage();
        System.out.println();
        System.out.println("Please, input grades for students:");
        System.out.println();

        char label = 'A';
        int id = 1;

        while (scanner.hasNextInt()) {
            int grade = scanner.nextInt();
            Student student = new Student(String.valueOf(label), id);
            gradeBook.addStudent(student, grade);
            System.out.printf("Student  %s:  %d%n", label, grade);

            if (id % 6 == 0) System.out.println();
            label++;
            id++;
        }

        System.out.println();
        gradeBook.displayGradeReport();

        scanner.close();
    }
}