import models.Book;
import models.Member;
import models.Transaction;
import services.LibraryService;
import exceptions.LibraryException;

import java.util.Scanner;

public class Main {
    private static LibraryService libraryService;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            libraryService = new LibraryService();
        } catch (LibraryException e) {
            System.out.println("Fatal Error: " + e.getMessage());
            return;
        }
        System.out.println("=== Library Management System ===");

        while (true) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View All Books");
            System.out.println("6. View All Members");
            System.out.println("7. View All Transactions");
            System.out.println("8. Search Books");
            System.out.println("9. Search Members");
            System.out.println("10. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        addBook();
                        break;
                    case "2":
                        addMember();
                        break;
                    case "3":
                        issueBook();
                        break;
                    case "4":
                        returnBook();
                        break;
                    case "5":
                        viewBooks();
                        break;
                    case "6":
                        viewMembers();
                        break;
                    case "7":
                        viewTransactions();
                        break;
                    case "8":
                        searchBooks();
                        break;
                    case "9":
                        searchMembers();
                        break;
                    case "10":
                        System.out.println("Exiting...");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void addBook() throws LibraryException {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Total Copies: ");
        int copies = Integer.parseInt(scanner.nextLine());

        Book book = new Book(id, title, author, isbn, copies);
        libraryService.addBook(book);
        System.out.println("Book added successfully.");
    }

    private static void addMember() throws LibraryException {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        Member member = new Member(id, name, email, phone);
        libraryService.addMember(member);
        System.out.println("Member added successfully.");
    }

    private static void issueBook() throws LibraryException {
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine();
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine();

        libraryService.issueBook(bookId, memberId);
        System.out.println("Book issued successfully.");
    }

    private static void returnBook() throws LibraryException {
        System.out.print("Enter Transaction ID: ");
        String txId = scanner.nextLine();

        libraryService.returnBook(txId);
        System.out.println("Book returned successfully.");
    }

    private static void viewBooks() {
        libraryService.getAllBooks().forEach(System.out::println);
    }

    private static void viewMembers() {
        libraryService.getAllMembers().forEach(System.out::println);
    }

    private static void viewTransactions() {
        libraryService.getAllTransactions().forEach(System.out::println);
    }

    private static void searchBooks() {
        System.out.print("Enter search term (Title/Author/ISBN): ");
        String query = scanner.nextLine();
        var results = libraryService.searchBooks(query);
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void searchMembers() {
        System.out.print("Enter search term (Name/Email/ID): ");
        String query = scanner.nextLine();
        var results = libraryService.searchMembers(query);
        if (results.isEmpty()) {
            System.out.println("No members found.");
        } else {
            results.forEach(System.out::println);
        }
    }
}
