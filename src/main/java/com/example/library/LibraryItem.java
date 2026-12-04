package com.example.library;

public abstract class LibraryItem implements Borrowable {

    private int id;
    private String title;
    private boolean borrowed;

    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
        this.borrowed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    @Override
    public void borrowItem() {
        if (!borrowed) {
            borrowed = true;
            System.out.println(title + " borrowed successfully!");
        } else {
            System.out.println("Item is already borrowed!");
        }
    }

    @Override
    public void returnItem() {
        if (borrowed) {
            borrowed = false;
            System.out.println(title + " returned successfully!");
        } else {
            System.out.println("Item was not borrowed!");
        }
    }

    public abstract String getItemType();

    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Type: " + getItemType());
        System.out.println("Status: " +
                (borrowed ? "Borrowed" : "Available"));
    }
}