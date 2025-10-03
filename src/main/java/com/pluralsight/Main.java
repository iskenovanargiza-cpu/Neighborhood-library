package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner homeScreen = new Scanner(System.in);
        Book listed = new Book(1, "34", "potter", false, "");
        Book[] bookList = {
                new Book(1, "ISBN-001", "Harry Potter", false, ""),
                new Book(2, "ISBN-002", "The Hobbit", false, ""),
                new Book(3, "ISBN-003", "Pride and Prejudice", false, ""),
                new Book(4, "ISBN-004", "To Kill a Mockingbird", false, ""),
                new Book(5, "ISBN-005", "The Great Gatsby", false, ""),
                new Book(6, "ISBN-006", "The Catcher in the Rye", false, ""),
                new Book(7, "ISBN-007", "Moby-Dick", false, ""),
                new Book(8, "ISBN-008", "The Lord of the Rings", false, ""),
                new Book(9, "ISBN-009", "Alice’s Adventures in Wonderland", false, ""),
                new Book(10, "ISBN-010", "Charlotte’s Web", false, ""),
                new Book(11, "ISBN-011", "The Lion, the Witch and the Wardrobe", false, ""),
                new Book(12, "ISBN-012", "Little Women", false, ""),
                new Book(13, "ISBN-013", "The Adventures of Tom Sawyer", false, ""),
                new Book(14, "ISBN-014", "Anne of Green Gables", false, ""),
                new Book(15, "ISBN-015", "The Secret Garden", false, ""),
                new Book(16, "ISBN-016", "Treasure Island", false, ""),
                new Book(17, "ISBN-017", "Robinson Crusoe", false, ""),
                new Book(18, "ISBN-018", "A Tale of Two Cities", false, ""),
                new Book(19, "ISBN-019", "The Jungle Book", false, ""),
                new Book(20, "ISBN-020", "The Wind in the Willows", false, "")
        };

        System.out.println("===Welcome to the Neighborhood Library===\n");
        while (true) {
            System.out.println("Please choose from the screen");
            System.out.println("   1. Show Available Books");
            System.out.println("   2. Show Checked Out Books");
            System.out.println("   3. Exit");
            System.out.println("Enter your command here:  ");
            int commandNumber = homeScreen.nextInt();
            homeScreen.nextLine();
            switch (commandNumber) {
                case 1:
                    availableBooks(bookList);
                    System.out.println("Please press - 1. Select a book to check out.\n -2. Exit to go back to the home screen");
                    String userInput = homeScreen.nextLine();
                    if ("1".equals(userInput)) {
                        System.out.println("Please enter your name");
                        String userName = homeScreen.nextLine();
                        System.out.println("Please enter id");
                        int userID = homeScreen.nextInt();
                        checkOutBooks(bookList, userName, userID);
                    } else if ("2".equals(userInput)) {
                        System.out.println(homeScreen);
                    }
                    break;
                case 2:
                    showCheckedOutbooks();
                    break;
                case 3:
                showCheckInbooks();
                break;
            }
        }
    }
    public static void checkOutBooks(Book[] booklist, String userName, int id) {
        for (Book book1 : booklist) {
            if (book1.getId() == id) {
                if (!book1.isCheckOut()) {
                    book1.checkOut(userName);
                }
            }
        }
    }
    public static void availableBooks(Book[] bookList) {
        for (Book book : bookList) {
            System.out.println(book.getId() + book.getIsbn() + book.getTitle());
        }
    }
    public static void showCheckedOutbooks(Books[] bookList) {
        for (Book book :bookList) {
            if (String checkedOutTo == userName
    }
}}


