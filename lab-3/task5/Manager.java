import java.util.Objects;
import java.util.Vector;

public class Manager extends Employee implements Cloneable {
    private Vector<Employee> team;
    private double bonus;

    public Manager() {
        super();
        this.team = new Vector<>();
        this.bonus = 0.0;
    }

    public Manager(String name, double salary, java.util.Date hireDate, String insuranceNumber, double bonus) {
        super(name, salary, hireDate, insuranceNumber);
        this.team = new Vector<>();
        this.bonus = bonus;
    }

    public Manager(Manager other) {
        super(other);
        this.bonus = other.bonus;
        this.team = new Vector<>();
        for (Employee e : other.team) {
            this.team.add(e.clone());
        }
    }

    public Vector<Employee> getTeam() {
        return team;
    }

    public void setTeam(Vector<Employee> team) {
        this.team = new Vector<>();
        for (Employee e : team) {
            this.team.add(e);
        }
    }

    public void addEmployee(Employee e) {
        team.add(e);
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public String toString() {
        return "Manager{name='" + getName() + "', salary=" + getSalary() +
                ", hireDate=" + getHireDate() +
                ", insuranceNumber='" + getInsuranceNumber() + "'" +
                ", bonus=" + bonus +
                ", teamSize=" + team.size() + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Manager)) return false;
        Manager other = (Manager) obj;
        return super.equals(other) &&
                Double.compare(bonus, other.bonus) == 0 &&
                Objects.equals(team, other.team);
    }

    @Override
    public int compareTo(Employee other) {
        if (other instanceof Manager) {
            Manager m = (Manager) other;
            int salaryCompare = Double.compare(this.getSalary(), m.getSalary());
            if (salaryCompare != 0) {
                return salaryCompare;
            }
            return Double.compare(this.bonus, m.bonus);
        }
        return Double.compare(this.getSalary(), other.getSalary());
    }

    @Override
    public Manager clone() {
        return new Manager(this);
    }
}