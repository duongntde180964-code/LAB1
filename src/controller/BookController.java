/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author TOAN
 */

import model.Book;
import model.BookList;

public class BookController {
    private BookList bookList;

    public BookController(BookList bookList) {
        this.bookList = bookList;
    }

    public void addBook(String id, String title, String author, double price, int quantity) {
        Book b = new Book(id, title, author, price, quantity);
        bookList.addBook(b);
    }

    public Book findBook(String id) {
        return bookList.searchById(id);
    }

    public boolean deleteBook(String id) {
        return bookList.removeById(id);
    }

    public void showAllBooks() {
        for (Book b : bookList.getBooks()) {
            System.out.println(b);
        }
    }
}

