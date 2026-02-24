package com.phonebook;

import java.util.Scanner;

import com.phonebook.services.PhonebookService;

public class App {
    public static void main(String[] args) {
        PhonebookService pb = new PhonebookService();
        Scanner sc = new Scanner(System.in);

        // Create a menu
        System.out.println("""
                [1] Add
                [2] Search
                [3] Remove
                [4] Display All
                [5] Save to CSV
                [0] Exit
                """);
        System.out.print("Choice: ");
        int choice = sc.nextInt();

        // Cases
        switch (choice) {
            case 1:

                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 0:
                System.out.println("Program ends....");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice! Choose from 1 to 5.\n");
                break;
        }

        //
    }
}