package models;

public class Book extends Item {
    private static final long serialVersionUID = 1L;
    private String author;
    private String isbn;
    private int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, String isbn, int totalCopies) {
        super(id, title);
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    @Override
    public String toString() {
        return super.toString() + ", Author: " + author + ", ISBN: " + isbn + ", Available: " + availableCopies + "/"
                + totalCopies;
    }
}
