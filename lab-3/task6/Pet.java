public class Pet implements Cloneable, Feedable, Playable {
    private String name;
    private String type;
    private int age;

    public Pet() {
        this.name = "";
        this.type = "";
        this.age = 0;
    }

    public Pet(String name, String type, int age) {
        this.name = name;
        this.type = type;
        this.age = age;
    }

    public Pet(Pet other) {
        this.name = other.name;
        this.type = other.type;
        this.age = other.age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public void feed() {
        System.out.println(name + " the " + type + " is eating.");
    }

    @Override
    public void play() {
        System.out.println(name + " the " + type + " is playing.");
    }

    @Override
    public Pet clone() {
        return new Pet(this);
    }

    @Override
    public String toString() {
        return "Pet{name='" + name + "', type='" + type + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Pet)) return false;

        Pet other = (Pet) obj;
        return this.age == other.age &&
                this.name.equals(other.name) &&
                this.type.equals(other.type);
    }
}