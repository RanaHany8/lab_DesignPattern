public class PhysicalBook extends Book {
    public PhysicalBook(String title) { super(title); }

    @Override
    public void borrowBook(User user) {
        System.out.println(" [Shelf Item] " + user.getName() + " picked up the physical book: " + getTitle());
    }
}