package LibraryManangement;
public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isIssued;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false; // By default, book is not issued
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    // Methods to issue/return book
    public void issueBook() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }

    // Display book info
    public void displayInfo() {
        System.out.println("ID: " + bookId + ", Title: " + title + ", Author: " + author + ", Issued: " + isIssued);
    }
}

