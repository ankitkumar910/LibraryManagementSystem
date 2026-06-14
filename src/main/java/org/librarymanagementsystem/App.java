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

        while (true) {
            int choice = choicePicker(sc);

            switch (choice) {
                // Book Management
                case 1 -> bookService.addBook(sc, email);
                case 2 -> bookService.updateBook(sc, email);
                case 3 -> System.out.println("Delete book — not implemented yet.");
                case 4 -> System.out.println("Search book — not implemented yet.");
                case 5 -> bookService.showAllBooks();
                case 6 -> System.out.println("Show available books — not implemented yet.");

                // Member Management
                case 7 -> memberService.addMember(sc, email);
                case 8 -> memberService.updateMember(sc, email);
                case 9 -> System.out.println("Delete member — not implemented yet.");
                case 10 -> System.out.println("Search member — not implemented yet.");

                // Issue / Return
                case 11 -> System.out.println("Issue book — not implemented yet.");
                case 12 -> System.out.println("Return book — not implemented yet.");

                // Reports
                case 13 -> System.out.println("Show issued books — not implemented yet.");
                case 14 -> System.out.println("Show books issued by member — not implemented yet.");
                case 15 -> System.out.println("Show overdue books — not implemented yet.");
                case 16 -> System.out.println("Most borrowed books — not implemented yet.");

                // Exit
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static int choicePicker(Scanner sc) {
        String prompt = """

           
                BOOK MANAGEMENT ---
                  1. Add a book✅
                  2. Update book✅
                  3. Delete book
                  4. Search book
                  5. Show all books✅
                  6. Show available books

                MEMBER MANAGEMENT ---
                  7. Add a member✅
                  8. Update member✅
                  9. Delete member
                 10. Search member (name/email)

                ISSUE / RETURN ---
                 11. Issue book
                 12. Return book

                REPORTS ---
                 13. Show issued books
                 14. Show books issued by member
                 15. Show overdue books
                 16. Most borrowed books (top 3)

                OTHER ---
                  0. Exit

                Your choice: """;
        System.out.print(prompt);
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    static void greet(){
        System.out.println("Welcome to Library Management System.\n.\n.\n.\nEnter your email :");
    }
}
