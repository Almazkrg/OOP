public class PhDStudent extends Student {
    private String researchTopic;

    public PhDStudent(String name, int age, String major, String researchTopic) {
        super(name, age, major);
        this.researchTopic = researchTopic;
    }

    @Override
    public String getOccupation() {
        return "PhD Student, research: " + researchTopic;
    }

    @Override
    protected boolean canHavePet(Animal pet) {
        return !(pet instanceof Dog);
    }

    @Override
    protected boolean canTakeCareOf(Animal pet) {
        return !(pet instanceof Dog);
    }
}