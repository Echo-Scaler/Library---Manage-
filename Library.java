import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;
    private String libraryName;
    
    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }
    
    // Book Management
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✓ Book added successfully: " + book.getTitle());
    }
    
    public void removeBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
        System.out.println("✓ Book removed successfully");
    }
    
    public Book findBookByIsbn(String isbn) {
        return books.stream()
                   .filter(book -> book.getIsbn().equals(isbn))
                   .findFirst()
                   .orElse(null);
    }
    
    public List<Book> searchBooksByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }
    
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        
        System.out.println("\n=== All Books in " + libraryName + " ===");
        for (Book book : books) {
            System.out.println(book);
        }
    }
    
    // Member Management
    public void addMember(Member member) {
        members.add(member);
        System.out.println("✓ Member registered successfully: " + member.getName());
    }
    
    public Member findMemberById(String memberId) {
        return members.stream()
                     .filter(member -> member.getMemberId().equals(memberId))
                     .findFirst()
                     .orElse(null);
    }
    
    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        
        System.out.println("\n=== All Members ===");
        for (Member member : members) {
            System.out.println(member);
        }
    }
    
    // Borrowing and Returning
    public boolean borrowBook(String memberId, String isbn) {
        Member member = findMemberById(memberId);
        Book book = findBookByIsbn(isbn);
        
        if (member == null) {
            System.out.println("✗ Member not found!");
            return false;
        }
        
        if (book == null) {
            System.out.println("✗ Book not found!");
            return false;
        }
        
        if (!book.isAvailable()) {
            System.out.println("✗ Book is already borrowed!");
            return false;
        }
        
        book.setAvailable(false);
        member.borrowBook(book);
        System.out.println("✓ Book borrowed successfully: " + book.getTitle());
        return true;
    }
    
    public boolean returnBook(String memberId, String isbn) {
        Member member = findMemberById(memberId);
        Book book = findBookByIsbn(isbn);
        
        if (member == null) {
            System.out.println("✗ Member not found!");
            return false;
        }
        
        if (book == null) {
            System.out.println("✗ Book not found!");
            return false;
        }
        
        if (!member.getBorrowedBooks().contains(book)) {
            System.out.println("✗ This member hasn't borrowed this book!");
            return false;
        }
        
        book.setAvailable(true);
        member.returnBook(book);
        System.out.println("✓ Book returned successfully: " + book.getTitle());
        return true;
    }
    
    public void displayMemberBooks(String memberId) {
        Member member = findMemberById(memberId);
        
        if (member == null) {
            System.out.println("✗ Member not found!");
            return;
        }
        
        System.out.println("\n=== Books borrowed by " + member.getName() + " ===");
        if (member.getBorrowedBooks().isEmpty()) {
            System.out.println("No books borrowed.");
        } else {
            for (Book book : member.getBorrowedBooks()) {
                System.out.println(book);
            }
        }
    }
}
