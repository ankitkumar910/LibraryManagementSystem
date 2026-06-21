package org.librarymanagementsystem;

import org.librarymanagementsystem.service.BookService;
import org.librarymanagementsystem.service.MemberService;

import java.util.Scanner;

public class App
{
    static Scanner sc = new Scanner(System.in);

    public static void main( String[] args )
    {
        greet();
        String email = sc.nextLine();
        if(email.isBlank()){
            System.out.println("Please enter a valid email.");
            return;
        }

        BookService bookService = new BookService();
        MemberService memberService = new MemberService();

        int keep = 1;
        while (keep == 1) {
            int category = mainMenuPicker(sc);

            if (category == 0) {
                System.out.println("Goodbye!");
                return;
            }

            switch (category) {
                case 1 -> handleBookMenu(sc, bookService, email);
                case 2 -> handleMemberMenu(sc, memberService, email);
                case 3 -> handleRecordMenu(sc, bookService);
                case 4 -> handleReportsMenu(sc, bookService);
                default -> System.out.println("Invalid choice.");
            }

            System.out.println("\n\nWant to keep running the program?\n" +
                               "Press 1 to keep alive the program, otherwise press any other key.");
            keep = sc.nextInt();
            sc.nextLine();
        }

    }

    private static void handleBookMenu(Scanner sc, BookService bookService, String email) {
        int choice = bookMenuPicker(sc);
        if (choice == 0) return;

        switch (choice) {
            case 1 -> bookService.addBook(sc, email);
            case 2 -> bookService.updateBook(sc, email);
            case 3 -> System.out.println("Delete book — Will be available soon.");
            case 4 -> bookService.searchBook(sc);
            case 5 -> bookService.showAllBooks();
            case 6 -> bookService.showAllAvailableBook();
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void handleMemberMenu(Scanner sc, MemberService memberService, String email) {
        int choice = memberMenuPicker(sc);
        if (choice == 0) return;

        switch (choice) {
            case 1 -> memberService.addMember(sc, email);
            case 2 -> memberService.updateMember(sc, email);
            case 3 -> System.out.println("Delete member — not implemented yet.");
            case 4 -> memberService.searchMember(sc);
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void handleRecordMenu(Scanner sc, BookService bookService) {
        int choice = recordMenuPicker(sc);
        if (choice == 0) return;

        switch (choice) {
            case 1 -> bookService.issueBook(sc);
            case 2 -> bookService.returnBook(sc);
            default -> System.out.println("Invalid choice.");
        }
    }

    private static void handleReportsMenu(Scanner sc, BookService bookService) {
        int choice = reportsMenuPicker(sc);
        if (choice == 0) return;

        switch (choice) {
            case 1 -> bookService.showIssuedBooks(sc);
            case 2 -> bookService.showIssuedBooksByMember(sc);
            case 3 -> bookService.showOverDueBooks();
            case 4 -> bookService.showMostBorrowedBook();
            default -> System.out.println("Invalid choice.");
        }
    }

    private static int mainMenuPicker(Scanner sc) {
        String prompt = """
                MAIN MENU ---
                  1. Book Management
                  2. Member Management
                  3. Record Management
                  4. Reports
                  0. Exit
                  Your choice:""";
        System.out.print(prompt);
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    private static int bookMenuPicker(Scanner sc) {
        String prompt = """
                BOOK MANAGEMENT ---
                  1. Add a book
                  2. Update book
                  3. Delete book
                  4. Search book
                  5. Show all books
                  6. Show available books
                  0. Back to main menu
                  Your choice:""";
        System.out.print(prompt);
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    private static int memberMenuPicker(Scanner sc) {
        String prompt = """
                MEMBER MANAGEMENT ---
                  1. Add a member
                  2. Update member
                  3. Delete member
                  4. Search member
                  0. Back to main menu
                  Your choice:""";
        System.out.print(prompt);
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    private static int recordMenuPicker(Scanner sc) {
        String prompt = """
                RECORD MANAGEMENT ---
                  1. Issue book
                  2. Return book
                  0. Back to main menu
                  Your choice:""";
        System.out.print(prompt);
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    private static int reportsMenuPicker(Scanner sc) {
        String prompt = """
                REPORTS ---
                  1. Show issued books
                  2. Show books issued by member
                  3. Show overdue books
                  4. Most borrowed books (top 3)
                  0. Back to main menu
                  Your choice:""";
        System.out.print(prompt);
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    static void greet(){
        System.out.println("Welcome to Library Management System.\n\nEnter your email :");
    }
}
