import java.util.Objects;

public abstract class Person {
    protected String name;
    protected int age;
    protected Animal pet;
    protected Animal originalPet;
    protected boolean caringForOtherPet;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public Animal getPet() {
        return pet;
    }
    public void assignPet(Animal pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null.");
        }
        if (!canHavePet(pet)) {
            throw new IllegalArgumentException(
                getClass().getSimpleName() + " cannot have pet of type " + pet.getClass().getSimpleName()
            );
        }
        if (this.pet != null) {
            throw new IllegalStateException(name + " already has a pet.");
        }
        this.pet = pet;
        this.originalPet = pet;
    }
    public void removePet() {
        this.pet = null;
        this.originalPet = null;
    }
    public boolean hasPet() {
        return pet != null;
    }
    public abstract String getOccupation();
    protected boolean canHavePet(Animal pet) {
        return true;
    }
    protected boolean canTakeCareOf(Animal pet) {
        return canHavePet(pet);
    }
    public void leavePetWith(Person caretaker) {
        if (caretaker == null) {
            throw new IllegalArgumentException("Caretaker cannot be null.");
        }
        if (!this.hasPet()) {
            throw new IllegalStateException(name + " does not have a pet to leave.");
        }
        if (caretaker.hasPet()) {
            throw new IllegalStateException(caretaker.name + " already has a pet.");
        }
        if (!caretaker.canTakeCareOf(this.pet)) {
            throw new IllegalStateException(caretaker.name + " cannot take care of " + this.pet.getClass().getSimpleName());
        }

        Animal temp = this.pet;
        this.pet = null;
        caretaker.pet = temp;
        caretaker.caringForOtherPet = true;
    }

    public void retrievePetFrom(Person caretaker) {
        if (caretaker == null) {
            throw new IllegalArgumentException("Caretaker cannot be null.");
        }
        if (this.pet != null) {
            throw new IllegalStateException(name + " already has a pet.");
        }
        if (this.originalPet == null) {
            throw new IllegalStateException(name + " has no original pet to retrieve.");
        }
        if (caretaker.pet == null) {
            throw new IllegalStateException(caretaker.name + " is not holding any pet.");
        }
        if (caretaker.pet != this.originalPet) {
            throw new IllegalStateException(caretaker.name + " is not holding " + name + "'s original pet.");
        }
        this.pet = caretaker.pet;
        caretaker.pet = null;
        caretaker.caringForOtherPet = false;
    }
    @Override
    public String toString() {
        String petInfo = (pet == null) ? "no pet" : pet.toString();
        String extra = caringForOtherPet ? " (temporarily caring for someone else's pet)" : "";
        return getClass().getSimpleName() +
                "{name='" + name + "', age=" + age +
                ", occupation='" + getOccupation() + "'" +
                ", pet=" + petInfo + extra + "}";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}