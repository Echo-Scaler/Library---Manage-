import java.util.List;
import java.util.Scanner;

public class LibraryManagementSystem {
    private static Library library;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        library = new Library("City Public Library");
        scanner = new Scanner(System.in);
        
        // Add some sample data
        initializeSampleData();
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addNewBook();
                    break;
                case 2:
                    displayAllBooks();
                    break;
                case 3:
                    searchBooks();
                    break;
                case 4:
                    registerMember();
                    break;
                case 5:
                    displayAllMembers();
                    break;
                case 6:
                    borrowBook();
                    break;
                case 7:
                    returnBook();
                    break;
                case 8:
                    viewMemberBooks();
                    break;
                case 9:
                    System.out.println("\nThank you for using " + library + "!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   LIBRARY MANAGEMENT SYSTEM            ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  1. Add New Book                       ║");
        System.out.println("║  2. Display All Books                  ║");
        System.out.println("║  3. Search Books                       ║");
        System.out.println("║  4. Register New Member                ║");
        System.out.println("║  5. Display All Members                ║");
        System.out.println("║  6. Borrow Book                        ║");
        System.out.println("║  7. Return Book                        ║");
        System.out.println("║  8. View Member's Borrowed Books       ║");
        System.out.println("║  9. Exit                               ║");
        System.out.println("╚════════════════════════════════════════╝");
    }
    
    private static void addNewBook() {
        System.out.println("\n--- Add New Book ---");
        String isbn = getStringInput("Enter ISBN: ");
        String title = getStringInput("Enter Title: ");
        String author = getStringInput("Enter Author: ");
        
        Book book = new Book(isbn, title, author);
        library.addBook(book);
    }
    
    private static void displayAllBooks() {
        library.displayAllBooks();
    }
    
    private static void searchBooks() {
        System.out.println("\n--- Search Books ---");
        String searchTerm = getStringInput("Enter book title to search: ");
        List<Book> results = library.searchBooksByTitle(searchTerm);
        
        if (results.isEmpty()) {
            System.out.println("No books found matching: " + searchTerm);
        } else {
            System.out.println("\nSearch Results:");
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }
    
    private static void registerMember() {
        System.out.println("\n--- Register New Member ---");
        String memberId = getStringInput("Enter Member ID: ");
        String name = getStringInput("Enter Name: ");
        String email = getStringInput("Enter Email: ");
        
        Member member = new Member(memberId, name, email);
        library.addMember(member);
    }
    
    private static void displayAllMembers() {
        library.displayAllMembers();
    }
    
    private static void borrowBook() {
        System.out.println("\n--- Borrow Book ---");
        String memberId = getStringInput("Enter Member ID: ");
        String isbn = getStringInput("Enter Book ISBN: ");
        
        library.borrowBook(memberId, isbn);
    }
    
    private static void returnBook() {
        System.out.println("\n--- Return Book ---");
        String memberId = getStringInput("Enter Member ID: ");
        String isbn = getStringInput("Enter Book ISBN: ");
        
        library.returnBook(memberId, isbn);
    }
    
    private static void viewMemberBooks() {
        System.out.println("\n--- View Member's Books ---");
        String memberId = getStringInput("Enter Member ID: ");
        
        library.displayMemberBooks(memberId);
    }
    
    private static void initializeSampleData() {
        // Add sample books
        library.addBook(new Book("978-0134685991", "Effective Java", "Joshua Bloch"));
        library.addBook(new Book("978-0596009205", "Head First Java", "Kathy Sierra"));
        library.addBook(new Book("978-0132350884", "Clean Code", "Robert Martin"));
        library.addBook(new Book("978-0201633610", "Design Patterns", "Gang of Four"));
        
        // Add sample members
        library.addMember(new Member("M001", "Alice Johnson", "alice@email.com"));
        library.addMember(new Member("M002", "Bob Smith", "bob@email.com"));
        
        System.out.println("\n✓ Sample data loaded successfully!");
    }
    
    // Helper methods for input
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }
}
