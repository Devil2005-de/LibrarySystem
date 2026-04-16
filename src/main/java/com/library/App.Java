package com.library;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Library Management System ---");
        
        System.out.print("Enter User Name: ");
        String name = sc.nextLine();
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();
        System.out.print("Number of Books: ");
        int books = sc.nextInt();
        System.out.print("Days Borrowed: ");
        int days = sc.nextInt();

        int limit = 7; // allowed days
        int extraDays = Math.max(0, days - limit);
        double fine = extraDays * 2.0 * books; // $2 fine per day per book

        System.out.println("\n--- Receipt ---");
        System.out.println("User: " + name + " (ID: " + id + ")");
        System.out.println("Books Issued: " + books);
        System.out.println("Total Fine: $" + fine);
    }
}
