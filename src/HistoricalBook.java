public class HistoricalBook extends Book {
    public HistoricalBook(String title) { super(title); }

    @Override
    public void borrowBook(User user) {
        System.out.println("[Archive Item] " + user.getName() + " is viewing the historical record: " + getTitle() + " (Handle with care!)");
    }
}