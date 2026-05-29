package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class BookList {
    private ArrayList<Book> books = new ArrayList<>();
    private String filename = "books.txt"; 

    public BookList() {
    }
    public BookList(String filename) {
        this.filename = filename;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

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
    public void loadFromFile() {
        books.clear(); 
        
        try (BufferedReader br = new BufferedReader(new FileReader(this.filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue; 
                
                String[] data = line.split(",");
                
                if (data.length >= 5) {
                    String id = data[0].trim();
                    String title = data[1].trim();
                    String author = data[2].trim();
                    double price = Double.parseDouble(data[3].trim());
                    int quantity = Integer.parseInt(data[4].trim());

                    Book b = new Book(id, title, author, price, quantity); 
                    books.add(b);
                }
            }
            System.out.println("Đọc file [" + this.filename + "] thành công! Đã nạp " + books.size() + " cuốn sách.");
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc file [" + this.filename + "]: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Lỗi định dạng số trong file: " + e.getMessage());
        }
    }

    public ArrayList<Book> searchByKeyword(String keyword) {
        ArrayList<Book> foundBooks = new ArrayList<>();
        
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) || 
                b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                foundBooks.add(b);
            }
        }
        return foundBooks;
    }
}