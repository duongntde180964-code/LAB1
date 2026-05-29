/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package book.management;

/**
 *
 * @author TOAN
 */
import model.BookList;
import controller.BookController;
import view.Menu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookList bookList = new BookList();
        BookController controller = new BookController(bookList);
        Menu menu = new Menu();
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while (running) {
            int choice = menu.showMenu();
            switch (choice) {
                case 1:
                    controller.showAllBooks();
                    break;
                case 2:
                    System.out.print("Enter ID: ");
                    String id = sc.next();
                    System.out.print("Enter Title: ");
                    String title = sc.next();
                    System.out.print("Enter Author: ");
                    String author = sc.next();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    controller.addBook(id, title, author, price, quantity);
                    break;
                case 3:
                    System.out.print("Enter ID to search: ");
                    String searchId = sc.next();
                    System.out.println(controller.findBook(searchId));
                    break;
                case 4:
                    System.out.print("Enter ID to remove: ");
                    String removeId = sc.next();
                    if (controller.deleteBook(removeId)) {
                        System.out.println("Removed successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;
                case 5:
                    running = false;
                    break;
            }
        }
    }
}


