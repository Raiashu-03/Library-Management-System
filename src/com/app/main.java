package com.app;
import com.service.Library;
import com.model.Book;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        while (true) {

            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title : ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author : ");
                    String author = sc.nextLine();

                    Book book = new Book(id, title, author);

                    library.addBook(book);

                    break;

                case 2:

                    library.displayBooks();

                    break;

                case 3:

                    System.out.print("Enter Book ID : ");
                    id = sc.nextInt();

                    library.searchBook(id);

                    break;

                case 4:

                    System.out.print("Enter Book ID : ");
                    id = sc.nextInt();

                    library.removeBook(id);

                    break;

                case 5:

                    System.out.print("Enter Book ID : ");
                    id = sc.nextInt();

                    library.issueBook(id);

                    break;

                case 6:

                    System.out.print("Enter Book ID : ");
                    id = sc.nextInt();

                    library.returnBook(id);

                    break;

                case 7:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }
}
