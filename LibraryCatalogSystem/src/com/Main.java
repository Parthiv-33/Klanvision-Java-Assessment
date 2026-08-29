package com;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n===== KLANVISION LIBRARY CATALOG SYSTEM =====");
            System.out.println("Total Books: " + library.getBookCount());
            System.out.println("Total Members: " + library.getMemberCount());

            System.out.println("\n1. Add Book");
            System.out.println("2. List All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Search Book by Author");
            System.out.println("6. Remove Book");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Add Member");
            System.out.println("10. Display All Members");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");

            // Menu input validation
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID!");
                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    if (title.trim().isEmpty()) {
                        System.out.println("Title cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    if (author.trim().isEmpty()) {
                        System.out.println("Author cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    if (category.trim().isEmpty()) {
                        System.out.println("Category cannot be empty!");
                        break;
                    }

                    Book book = new Book(id, title, author, category);
                    library.addBook(book);
                    break;

                case 2:

                    library.displayAllBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID to search: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID!");
                        sc.nextLine();
                        break;
                    }

                    int searchId = sc.nextInt();
                    sc.nextLine();

                    library.searchBook(searchId);
                    break;

                case 4:

                    System.out.print("Enter Book Title to search: ");
                    String searchTitle = sc.nextLine();

                    if (searchTitle.trim().isEmpty()) {
                        System.out.println("Title cannot be empty!");
                        break;
                    }

                    library.searchBookByTitle(searchTitle);
                    break;

                case 5:

                    System.out.print("Enter Author Name to search: ");
                    String searchAuthor = sc.nextLine();

                    if (searchAuthor.trim().isEmpty()) {
                        System.out.println("Author name cannot be empty!");
                        break;
                    }

                    library.searchBookByAuthor(searchAuthor);
                    break;

                case 6:

                    System.out.print("Enter Book ID to remove: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID!");
                        sc.nextLine();
                        break;
                    }

                    int removeId = sc.nextInt();
                    sc.nextLine();

                    library.removeBook(removeId);
                    break;

                case 7:

                    System.out.print("Enter Book ID to issue: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID!");
                        sc.nextLine();
                        break;
                    }

                    int issueId = sc.nextInt();
                    sc.nextLine();

                    library.issueBook(issueId);
                    break;

                case 8:

                    System.out.print("Enter Book ID to return: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID!");
                        sc.nextLine();
                        break;
                    }

                    int returnId = sc.nextInt();
                    sc.nextLine();

                    library.returnBook(returnId);
                    break;

                case 9:

                    System.out.print("Enter Member ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Member ID!");
                        sc.nextLine();
                        break;
                    }

                    int memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String memberName = sc.nextLine();

                    if (memberName.trim().isEmpty()) {
                        System.out.println("Member name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    if (phone.trim().isEmpty()) {
                        System.out.println("Phone cannot be empty!");
                        break;
                    }

                    Member member = new Member(memberId, memberName, phone);
                    library.addMember(member);
                    break;

                case 10:

                    library.displayAllMembers();
                    break;

                case 11:

                    System.out.println(
                        "Thank you for using KLANVISION Library Catalog System!"
                    );

                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice! Please choose 1-11.");
            }
        }
    }
}