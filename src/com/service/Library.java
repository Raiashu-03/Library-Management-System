package com.service;
import com.model.Book;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getId() == book.getId()) {
                System.out.println("Book ID already exists.");
                return;
            }
        }

        books.add(book);
        System.out.println("Book Added Successfully.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available.");
            return;
        }

        for (Book book : books) {
            System.out.println("-------------------------");
            System.out.println(book);
        }
    }

    public void searchBook(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                System.out.println(book);
                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public void removeBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                books.remove(book);
                System.out.println("Book Removed Successfully.");
                return;
            }

        }

        System.out.println("Book Not Found.");
    }

    public void issueBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (book.isIssued()) {
                    System.out.println("Book Already Issued.");
                } else {
                    book.setIssued(true);
                    System.out.println("Book Issued Successfully.");
                }

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public void returnBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (!book.isIssued()) {
                    System.out.println("Book Already Available.");
                } else {
                    book.setIssued(false);
                    System.out.println("Book Returned Successfully.");
                }

                return;
            }

        }

        System.out.println("Book Not Found.");
    }
}
