import java.util.*;

public class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    public void addBook(Book b) {
        books.put(b.getId(), b);
        System.out.println("Book added successfully!");
    }

    public void addMember(Member m) {
        members.put(m.getMemberId(), m);
        System.out.println("Member added successfully!");
    }

    public void issueBook(String bookId, String memberId) {
        Book b = books.get(bookId);

        if (b == null) {
            System.out.println("Book not found.");
            return;
        }
        if (b.isIssued()) {
            System.out.println("Book already issued.");
            return;
        }
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found.");
            return;
        }

        b.issue();
        System.out.println("Book issued to " + memberId);
    }

    public void returnBook(String bookId) {
        Book b = books.get(bookId);

        if (b == null) {
            System.out.println("Book not found.");
            return;
        }

        b.returnBook();
        System.out.println("Book returned!");
    }

    public void showAllBooks() {
        books.values().forEach(System.out::println);
    }

    public void searchByTitle(String title) {
        books.values().stream()
             .filter(b -> b.getTitle().equalsIgnoreCase(title))
             .forEach(System.out::println);
    }
}
