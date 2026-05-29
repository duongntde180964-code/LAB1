/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author TOAN
 */
import java.util.ArrayList;

public class BookList {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public Book searchById(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) {
                return b;
            }
        }
        return null;
    }

    public boolean removeById(String id) {
        Book b = searchById(id);
        if (b != null) {
            books.remove(b);
            return true;
        }
        return false;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }
}

