package partb;
public class Magazine extends LibraryItem {
    private int issueNumber;
    public Magazine(String title, String author, int year, int issueNumber) {
        super(title, author, year);
        this.issueNumber = issueNumber;
    }
    @Override
    public String getItemType() {
        return "Magazine";
    }
    @Override
    public String toString() {
        return super.toString() + " Issue: " + issueNumber;
    }
}