import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Show All Books");
            System.out.println("6. Search Book by Title");
            System.out.println("7. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Book Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    String mid = sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String mname = sc.nextLine();
                    library.addMember(new Member(mid, mname));
                    break;

                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    String bid = sc.nextLine();
                    System.out.print("Enter Member ID: ");
                    String mem = sc.nextLine();
                    library.issueBook(bid, mem);
                    break;

                case 4:
                    System.out.print("Enter Book ID to return: ");
                    String rid = sc.nextLine();
                    library.returnBook(rid);
                    break;

                case 5:
                    library.showAllBooks();
                    break;

                case 6:
                    System.out.print("Enter title to search: ");
                    String t = sc.nextLine();
                    library.searchByTitle(t);
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    return;
            }
        }
    }
}
