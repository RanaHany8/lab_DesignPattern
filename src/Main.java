public class Main {
    public static void main(String[] args) {
      
        BookRepository repo = new InMemoryBookRepository();
        
      
        repo.add(new EBook("Java Programming"));
        repo.add(new PhysicalBook("Clean Code"));
        repo.add(new HistoricalBook("History of Egypt"));

 
        LibraryService library = new LibraryService(repo);
        User rana = new User("Rana Hany");

        System.out.println("--- Library System with Polymorphism ---");
        
        rana.borrowBook(library, "Java Programming");  
        rana.borrowBook(library, "Clean Code");       
        rana.borrowBook(library, "History of Egypt"); 
    }
}