
package com.example.library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Adding books and magazines
        library.addItem(
            new Book(101, "Java Programming", "James Gosling"));

        library.addItem(
            new Magazine(102, "Software Engineering", 5));

        library.addItem(
            new Book(103, "Python Basics", "Guido van Rossum"));

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Display All Items");
            System.out.println("2. Borrow Item");
            System.out.println("3. Return Item");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.displayAllItems();
                    break;

                case 2:
                    System.out.print("Enter Item ID: ");
                    library.borrowItem(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Item ID: ");
                    library.returnItem(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Thank you for using Library System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
