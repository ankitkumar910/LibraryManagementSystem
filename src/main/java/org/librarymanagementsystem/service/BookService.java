package org.librarymanagementsystem.service;


import org.librarymanagementsystem.dao.BookDao;
import org.librarymanagementsystem.entity.Book;
import org.librarymanagementsystem.pojo.BookShow;
import java.util.List;
import java.util.Scanner;

public class BookService {
    BookDao bookDao = new BookDao();
    public void addBook(Scanner sc,String email) {

        System.out.println("Enter title of book ");
        String title = sc.nextLine();
        System.out.println("Enter isbn ");
        String isbn = sc.nextLine();
        System.out.println("Enter the name author? ");
        String author = sc.nextLine();
        System.out.println("Enter category ");
        String category = sc.nextLine();
        System.out.println("Enter total copies ");
        int totalCopies = sc.nextInt();
        sc.nextLine();
        int availableCopies = totalCopies;

        Book book = new Book(title,isbn,author,category,totalCopies,availableCopies);

        boolean bookAdded = bookDao.addBook(book);
        if(bookAdded) System.out.println("Book added.✅");
        else System.out.println("Book not added.");
    }

    public void showAllBooks() {

        List<BookShow> books = bookDao.showAllBooks();
        if(books.isEmpty()){
            System.out.println("No book found.");
        }

        for(BookShow bookShow : books){
       
            System.out.println("Id : " + bookShow.getId());
            System.out.println("Title : " + bookShow.getTitle());
            System.out.println("Author : " + bookShow.getAuthor());

            System.out.println("--------------------------------");

        }

    }

    public void updateBook(Scanner sc, String email) {
        System.out.println("Enter book id to update ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("""
                Enter what you want to update?
                1. Title
                2. ISBN
                3. Author
                4. Category
                5. Total copies
                6. Available copies
                
                Your choice:""");
        int choice = sc.nextInt();
        sc.nextLine();

        Book book = new Book("", "", "", "", 0, 0);

        switch (choice) {
            case 1 -> {
                System.out.println("Enter new title ");
                book.setTitle(sc.nextLine());
            }
            case 2 -> {
                System.out.println("Enter new ISBN ");
                book.setIsbn(sc.nextLine());
            }
            case 3 -> {
                System.out.println("Enter new author ");
                book.setAuthor(sc.nextLine());
            }
            case 4 -> {
                System.out.println("Enter new category ");
                book.setCategory(sc.nextLine());
            }
            case 5 -> {
                System.out.println("Enter new total copies ");
                book.setTotalCopies(sc.nextInt());
                sc.nextLine();
            }
            case 6 -> {
                System.out.println("Enter new available copies ");
                book.setAvailableCopies(sc.nextInt());
                sc.nextLine();
            }
            default -> {
                System.out.println("Invalid choice.");
                
                return;
            }
        }

        boolean updated = bookDao.updateBook(book, id);
        System.out.println(updated ? "Book updated.✅" : "Book not updated.");
    }
}
