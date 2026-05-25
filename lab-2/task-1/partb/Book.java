package partb;
public class Book extends LibraryItem {
    private int numberOfPages;
    public Book(String title, String author, int year, int numberOfPages) {
        super(title, author, year);
        this.numberOfPages = numberOfPages;
    }
    public int getNumberOfPages() {
        return numberOfPages;
    }
    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
    @Override
    public String getItemType() {
        return "Book";
    }
    @Override
    public String toString() {
        return super.toString() + ", Pages: " + numberOfPages;
    }
}
