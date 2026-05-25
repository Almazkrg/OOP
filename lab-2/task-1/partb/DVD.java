package partb;
public class DVD extends LibraryItem {
    private int durationMinutes;
    public DVD(String title, String author, int year, int durationMinutes) {
        super(title, author, year);
        this.durationMinutes = durationMinutes;
    }
    public int getDurationMinutes() {
        return durationMinutes;
    }
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    @Override
    public String getItemType() {
        return "DVD";
    }
    @Override
    public String toString() {
        return super.toString() + ", Duration: " + durationMinutes + " min";
    }
}
