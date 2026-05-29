/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author TOAN
 */
import java.util.Scanner;

public class Menu {
    private Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("===== BOOK MANAGEMENT =====");
        System.out.println("1. List all books");
        System.out.println("2. Add new book");
        System.out.println("3. Search book by ID");
        System.out.println("4. Remove book by ID");
        System.out.println("5. Quit");
        System.out.print("Choose an option: ");
        return sc.nextInt();
    }
}
