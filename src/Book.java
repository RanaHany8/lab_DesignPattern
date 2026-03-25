public abstract class Book {
    private String title;
    private boolean available = true;

    public Book(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

   
    public abstract void borrowBook(User user);
}