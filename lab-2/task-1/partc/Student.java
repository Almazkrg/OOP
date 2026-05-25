package partc;
import java.util.Objects;
public class Student extends Person {
    private String studentId;
    public Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }
    public String getStudentId() {
        return studentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    @Override
    public String toString() {
        return super.toString() + ", Student ID: " + studentId;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return getAge() == student.getAge() &&
               Objects.equals(getName(), student.getName()) &&
               Objects.equals(studentId, student.studentId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(getName(), getAge(), studentId);
    }
}