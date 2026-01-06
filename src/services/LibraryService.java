package services;

import exceptions.LibraryException;
import models.Book;
import models.Member;
import models.Transaction;
import utils.FileHandler;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LibraryService {
    private List<Book> books;
    private List<Member> members;
    private List<Transaction> transactions;

    private static final String BOOKS_FILE = "data/books.dat";
    private static final String MEMBERS_FILE = "data/members.dat";
    private static final String TRANSACTIONS_FILE = "data/transactions.dat";

    public LibraryService() throws LibraryException {
        try {
            books = FileHandler.loadFromFile(BOOKS_FILE);
            members = FileHandler.loadFromFile(MEMBERS_FILE);
            transactions = FileHandler.loadFromFile(TRANSACTIONS_FILE);
        } catch (Exception e) {
            books = new ArrayList<>();
            members = new ArrayList<>();
            transactions = new ArrayList<>();
        }
    }

    private void saveData() throws LibraryException {
        try {
            FileHandler.saveToFile(BOOKS_FILE, books);
            FileHandler.saveToFile(MEMBERS_FILE, members);
            FileHandler.saveToFile(TRANSACTIONS_FILE, transactions);
        } catch (IOException e) {
            throw new LibraryException("Failed to save data: " + e.getMessage());
        }
    }

    public void addBook(Book book) throws LibraryException {
        books.add(book);
        saveData();
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public List<Book> searchBooks(String query) {
        String lowerQuery = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lowerQuery) ||
                        b.getAuthor().toLowerCase().contains(lowerQuery) ||
                        b.getIsbn().contains(query))
                .collect(Collectors.toList());
    }

    public Book findBookById(String id) throws LibraryException {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new LibraryException("Book not found with ID: " + id));
    }

    public void addMember(Member member) throws LibraryException {
        members.add(member);
        saveData();
    }

    public List<Member> getAllMembers() {
        return members;
    }

    public List<Member> searchMembers(String query) {
        String lowerQuery = query.toLowerCase();
        return members.stream()
                .filter(m -> m.getName().toLowerCase().contains(lowerQuery) ||
                        m.getEmail().toLowerCase().contains(lowerQuery) ||
                        m.getId().contains(query))
                .collect(Collectors.toList());
    }

    public Member findMemberById(String id) throws LibraryException {
        return members.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new LibraryException("Member not found with ID: " + id));
    }

    public void issueBook(String bookId, String memberId) throws LibraryException {
        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (book.getAvailableCopies() <= 0) {
            throw new LibraryException("Book is not available for issue.");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        String txId = "TX-" + System.currentTimeMillis();
        Transaction transaction = new Transaction(txId, bookId, memberId, LocalDate.now());
        transactions.add(transaction);
        saveData();
    }

    public void returnBook(String transactionId) throws LibraryException {
        Transaction tx = transactions.stream()
                .filter(t -> t.getTransactionId().equals(transactionId))
                .findFirst()
                .orElseThrow(() -> new LibraryException("Transaction not found."));

        if (tx.isReturned()) {
            throw new LibraryException("Book already returned.");
        }

        Book book = findBookById(tx.getBookId());
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        tx.returnBook(LocalDate.now());
        saveData();
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }
}
