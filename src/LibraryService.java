public class LibraryService {
    private final BookRepository repository;

    public LibraryService(BookRepository repository) {
        this.repository = repository;
    }

    public void borrowBook(User user, String title) {
        Book book = repository.findByTitle(title);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            book.borrowBook(user); 
        } else {
            System.out.println(" Sorry " + user.getName() + ", [" + title + "] is not available.");
        }
    }

    public void returnBook(String title) {
        Book book = repository.findByTitle(title);
        if (book != null) {
            book.setAvailable(true);
            System.out.println(" Book [" + title + "] has been returned to the system.");
        }
    }
}