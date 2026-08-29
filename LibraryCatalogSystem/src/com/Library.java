package com;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getBookId() == book.getBookId()) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display All Books
    public void displayAllBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        for (Book book : books) {
            book.displayBook();
            System.out.println("-------------------");
        }
    }

    // Search Book by ID
    public void searchBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                System.out.println("Book Found!");
                book.displayBook();
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Search Book by Title
    public void searchBookByTitle(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Book Found!");
                book.displayBook();
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Search Book by Author
    public void searchBookByAuthor(String author) {

        boolean found = false;

        for (Book book : books) {

            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println("Book Found!");
                book.displayBook();
                System.out.println("-------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book Not Found!");
        }
    }

    // Remove Book
    public void removeBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                books.remove(book);
                System.out.println("Book removed successfully!");
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Issue Book
    public void issueBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (book.isIssued()) {
                    System.out.println("Book is already issued!");
                } else {
                    book.issueBook();
                    System.out.println("Book issued successfully!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Return Book
    public void returnBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {

                if (book.isIssued()) {
                    book.returnBook();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book is already available!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Total Book Count
    public int getBookCount() {
        return books.size();
    }

    // Add Member
    public void addMember(Member member) {

        for (Member m : members) {

            if (m.getMemberId() == member.getMemberId()) {
                System.out.println("Member ID already exists!");
                return;
            }
        }

        members.add(member);
        System.out.println("Member added successfully!");
    }

    // Display All Members
    public void displayAllMembers() {

        if (members.isEmpty()) {
            System.out.println("No members available!");
            return;
        }

        for (Member member : members) {
            member.displayMember();
            System.out.println("-------------------");
        }
    }

    // Total Member Count
    public int getMemberCount() {
        return members.size();
    }
}