package com.example.library;

public class Book extends LibraryItem {

    private String author;

    public Book(int id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Author: " + author);
        System.out.println("-----------------------------");
    }
}