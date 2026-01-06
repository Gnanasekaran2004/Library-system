package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private String transactionId;
    private String bookId;
    private String memberId;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private boolean isReturned;

    public Transaction(String transactionId, String bookId, String memberId, LocalDate issueDate) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.isReturned = false;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void returnBook(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.isReturned = true;
    }

    @Override
    public String toString() {
        return "TxID: " + transactionId + ", BookID: " + bookId + ", MemID: " + memberId + ", Issued: " + issueDate
                + ", Returned: " + (isReturned ? returnDate : "No");
    }
}
