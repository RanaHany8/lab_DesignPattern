public class User {
    private String name;

    public User(String name) { this.name = name; }
    public String getName() { return name; }

    public void borrowBook(LibraryService library, String title) {
        library.borrowBook(this, title);
    }

    public void returnBook(LibraryService library, String title) {
        library.returnBook(title);
    }
}