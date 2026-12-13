package com.example.booknest;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private String genre;
    private int totalPages;
    private int pagesRead;
    private String status;      // "To Read", "Currently Reading", "Completed"
    private int isFavourite;    // 0 = No, 1 = Yes
    private String dateAdded;

    // Constructor for creating a new book (before SQLite assigns bookId)
    public Book(String title, String author, String genre, int totalPages, int pagesRead, String status, int isFavourite, String dateAdded) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalPages = totalPages;
        this.pagesRead = pagesRead;
        this.status = status;
        this.isFavourite = isFavourite;
        this.dateAdded = dateAdded;
    }

    // Constructor for reading an existing book from SQLite
    public Book(int bookId, String title, String author, String genre, int totalPages, int pagesRead, String status, int isFavourite, String dateAdded) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalPages = totalPages;
        this.pagesRead = pagesRead;
        this.status = status;
        this.isFavourite = isFavourite;
        this.dateAdded = dateAdded;
    }

    // Completion percentage = (Pages Read ÷ Total Pages) × 100
    public int getCompletionPercentage() {
        if (totalPages <= 0) return 0;
        int percent = (int) Math.round(((double) pagesRead / totalPages) * 100);
        return Math.min(percent, 100);
    }

    // Getters and Setters
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }

    public int getPagesRead() { return pagesRead; }
    public void setPagesRead(int pagesRead) { this.pagesRead = pagesRead; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getIsFavourite() { return isFavourite; }
    public void setIsFavourite(int isFavourite) { this.isFavourite = isFavourite; }

    public String getDateAdded() { return dateAdded; }
    public void setDateAdded(String dateAdded) { this.dateAdded = dateAdded; }
}
