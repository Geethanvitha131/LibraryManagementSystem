
package com.example.library;

import java.util.ArrayList;

public class Library {

    private ArrayList<LibraryItem> items = new ArrayList<>();

    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("Item added successfully!");
        System.out.println("Updated directly from GitHub!");
    }

    public void displayAllItems() {

        if (items.isEmpty()) {
            System.out.println("Library is empty!");
            return;
        }

        for (LibraryItem item : items) {
            item.displayDetails();
        }
    }

    public void borrowItem(int id) {

        for (LibraryItem item : items) {
            if (item.getId() == id) {
                item.borrowItem();
                return;
            }
        }

        System.out.println("Item not found!");
    }

    public void returnItem(int id) {

        for (LibraryItem item : items) {
            if (item.getId() == id) {
                item.returnItem();
                return;
            }
        }

        System.out.println("Item not found!");
    }

    // Developer 2: Count total library items
    public void countItems() {
        System.out.println("Total items in library: " + items.size());
    }

    // Developer 2: Search library item by title
    public void searchItem(String title) {

        boolean found = false;

        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Item Found!");
                item.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Item not found!");
        }
    }
}
