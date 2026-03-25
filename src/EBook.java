public class EBook extends Book {
    public EBook(String title) { super(title); }

    @Override
    public void borrowBook(User user) {
        System.out.println("[Digital Access] " + user.getName() + " is downloading the e-book: " + getTitle());
    }
}