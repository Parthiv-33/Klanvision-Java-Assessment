package com;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private boolean issued;

    public Book(int bookId, String title, String author, String category) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.issued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public boolean isIssued() {
        return issued;
    }

    public void issueBook() {
        issued = true;
    }

    public void returnBook() {
        issued = false;
    }

    public void displayBook() {

        System.out.println("Book ID  : " + bookId);
        System.out.println("Title    : " + title);
        System.out.println("Author   : " + author);
        System.out.println("Category : " + category);

        if (issued) {
            System.out.println("Status   : Issued");
        } else {
            System.out.println("Status   : Available");
        }
    }
}