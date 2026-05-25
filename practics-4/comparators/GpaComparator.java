package comparators;
import java.util.Comparator;
import people.Student;
public class GpaComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        return Integer.compare(a.getGpa(), b.getGpa());
    }
}